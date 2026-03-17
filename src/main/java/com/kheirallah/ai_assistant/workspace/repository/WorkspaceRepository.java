package com.kheirallah.ai_assistant.workspace.repository;

import com.kheirallah.ai_assistant.auth.entity.User;
import com.kheirallah.ai_assistant.workspace.entity.Workspace;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkspaceRepository extends JpaRepository<Workspace, Long> {
    List<Workspace> findByOwner(User user);
}
