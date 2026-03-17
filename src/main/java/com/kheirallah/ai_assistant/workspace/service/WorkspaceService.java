package com.kheirallah.ai_assistant.workspace.service;

import com.kheirallah.ai_assistant.auth.entity.User;
import com.kheirallah.ai_assistant.auth.repository.UserRepository;
import com.kheirallah.ai_assistant.workspace.dto.CreateWorkspaceRequest;
import com.kheirallah.ai_assistant.workspace.entity.Workspace;
import com.kheirallah.ai_assistant.workspace.repository.WorkspaceRepository;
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
public class WorkspaceService {
    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;

    public Workspace createWorkspace(CreateWorkspaceRequest request) {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Workspace workspace = Workspace.builder()
                .name(request.getName())
                .description(request.getDescription())
                .owner(user)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        Workspace savedWorkspace = workspaceRepository.save(workspace);

        WorkspaceMember ownerMember = WorkspaceMember.builder()
                .workspace(savedWorkspace)
                .user(user)
                .role("OWNER")
                .joinedAt(LocalDateTime.now())
                .build();
        workspaceMemberRepository.save(ownerMember);

        return savedWorkspace;
    }

    public List<Workspace> getMyWorkspaces() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return workspaceRepository.findByOwner(user);
    }

    public Workspace getWorkspaceById(Long id) {
        return workspaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workspace not found"));
    }

    public void deleteWorkspace(Long id) {
        Workspace workspace = workspaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workspace not found"));
        workspaceRepository.delete(workspace);
    }
}
