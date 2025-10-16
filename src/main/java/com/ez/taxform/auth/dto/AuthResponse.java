package com.ez.taxform.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class AuthResponse {
    private String token;
    private String userName;
    private String fullName;
    private String email;

}
