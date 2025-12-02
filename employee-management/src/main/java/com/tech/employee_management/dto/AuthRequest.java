package com.tech.employee_management.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}
