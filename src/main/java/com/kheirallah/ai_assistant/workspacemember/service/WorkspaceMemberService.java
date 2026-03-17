package com.kheirallah.ai_assistant.workspacemember.service;

import com.kheirallah.ai_assistant.auth.entity.User;
import com.kheirallah.ai_assistant.auth.repository.UserRepository;
import com.kheirallah.ai_assistant.workspace.entity.Workspace;
import com.kheirallah.ai_assistant.workspace.repository.WorkspaceRepository;
import com.kheirallah.ai_assistant.workspacemember.dto.AddMemberRequest;
import com.kheirallah.ai_assistant.workspacemember.dto.UpdateMemberRoleRequest;
import com.kheirallah.ai_assistant.workspacemember.entity.WorkspaceMember;
import com.kheirallah.ai_assistant.workspacemember.repository.WorkspaceMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkspaceMemberService {
    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;

    public void addMember(Long WorkspaceId, AddMemberRequest request){
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User loggedUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Workspace workspace = workspaceRepository.findById(WorkspaceId)
                .orElseThrow(() -> new RuntimeException("Workspace not found"));
        WorkspaceMember Member = workspaceMemberRepository.findByWorkspaceAndUser(workspace,loggedUser)
                .orElseThrow(() -> new RuntimeException("Not workspace member"));
        if (!Member.getRole().equals("OWNER")&&!Member.getRole().equals("ADMIN"))
            throw new RuntimeException("Not authorized to add members");

        User invitedUser = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        workspaceMemberRepository.findByWorkspaceAndUser(workspace, invitedUser)
                .ifPresent(member -> {
                    throw new RuntimeException("User already member");
                });

        WorkspaceMember newMember = WorkspaceMember.builder()
                .workspace(workspace)
                .user(invitedUser)
                .role(request.getRole())
                .joinedAt(LocalDateTime.now())
                .build();
        workspaceMemberRepository.save(newMember);
    }

    public List<WorkspaceMember> getMembers(Long workspaceId) {
        Workspace workspace = workspaceRepository.findById(workspaceId)
                .orElseThrow(() -> new RuntimeException("Workspace not found"));

        return workspaceMemberRepository.findByWorkspace(workspace);
    }

    public void removeMember(Long workspaceId, Long userId) {
        WorkspaceMember member = workspaceMemberRepository.findByWorkspaceIdAndUserId(workspaceId, userId)
                        .orElseThrow(() -> new RuntimeException("Member not found"));
        if (member.getRole().equals("OWNER")) {
            throw new RuntimeException("Cannot remove workspace owner");
        }
        workspaceMemberRepository.delete(member);
    }

    public void updateMemberRole(Long workspaceId, Long userId, UpdateMemberRoleRequest request){
        WorkspaceMember member = workspaceMemberRepository.findByWorkspaceIdAndUserId(workspaceId, userId)
                        .orElseThrow(() -> new RuntimeException("Member not found"));
        if (member.getRole().equals("OWNER")) {
            throw new RuntimeException("Cannot change owner role");
        }
        member.setRole(request.getRole());
        workspaceMemberRepository.save(member);
    }
}
