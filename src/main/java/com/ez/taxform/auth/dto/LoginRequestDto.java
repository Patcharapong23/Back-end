package com.ez.taxform.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequestDto {
    @NotBlank
    @Size(min = 4, max = 50)
    private String userName;

    @NotBlank
    @Size(min = 8, max = 120)
    private String password;
}
