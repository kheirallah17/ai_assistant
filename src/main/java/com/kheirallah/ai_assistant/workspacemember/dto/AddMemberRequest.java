package com.kheirallah.ai_assistant.workspacemember.dto;

import lombok.Data;

@Data
public class AddMemberRequest {
    private String email;
    private String role;
}
