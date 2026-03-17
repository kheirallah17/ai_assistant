package com.kheirallah.ai_assistant.workspacemember.controller;

import com.kheirallah.ai_assistant.workspacemember.dto.AddMemberRequest;
import com.kheirallah.ai_assistant.workspacemember.dto.UpdateMemberRoleRequest;
import com.kheirallah.ai_assistant.workspacemember.entity.WorkspaceMember;
import com.kheirallah.ai_assistant.workspacemember.service.WorkspaceMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workspaces")
@RequiredArgsConstructor
public class WorkspaceMemberController {
    private final WorkspaceMemberService workspaceMemberService;

    @PostMapping("/{workspaceId}/members")
    public void addMember(@PathVariable Long workspaceId, @RequestBody AddMemberRequest request){
        workspaceMemberService.addMember(workspaceId, request);
    }
    @GetMapping("/{workspaceId}/members")
    public List<WorkspaceMember> getMembers(@PathVariable Long workspaceId){
        return workspaceMemberService.getMembers(workspaceId);
    }
    @DeleteMapping("/{workspaceId}/members/{userId}")
    public void removeMember(@PathVariable Long workspaceId, @PathVariable Long userId){
        workspaceMemberService.removeMember(workspaceId, userId);
    }
    @PatchMapping("/{workspaceId}/members/{userId}")
    public void updateRole(@PathVariable Long workspaceId, @PathVariable Long userId,
                           @RequestBody UpdateMemberRoleRequest request){
        workspaceMemberService.updateMemberRole(workspaceId, userId, request);
    }
}
