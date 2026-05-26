package com.crusos.infrastructure.adapter.in.web.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String usernameOrEmail;
    private String password;
}
