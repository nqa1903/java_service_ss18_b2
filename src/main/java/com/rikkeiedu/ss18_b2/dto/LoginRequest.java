package com.rikkeiedu.ss18_b2.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}