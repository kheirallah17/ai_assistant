package com.kheirallah.ai_assistant.workspacemember.repository;

import com.kheirallah.ai_assistant.auth.entity.User;
import com.kheirallah.ai_assistant.workspace.entity.Workspace;
import com.kheirallah.ai_assistant.workspacemember.entity.WorkspaceMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkspaceMemberRepository extends JpaRepository<WorkspaceMember,Long> {
    List <WorkspaceMember> findByWorkspace(Workspace workspace);

    Optional<WorkspaceMember> findByWorkspaceAndUser(Workspace workspace, User user);
    Optional<WorkspaceMember> findByWorkspaceIdAndUserId(Long workspaceId, Long userId);
}
