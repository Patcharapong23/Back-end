package com.ez.taxform.auth.controller;

import com.ez.taxform.auth.dto.AuthResponse;
import com.ez.taxform.auth.dto.LoginRequestDto;
import com.ez.taxform.auth.dto.RegisterRequestDto;
import com.ez.taxform.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService auth;

    public AuthController(AuthService auth) {
        this.auth = auth;
    }

    @GetMapping("/_ping")
    public Map<String, Object> ping() {
        return Map.of("ok", true, "ts", System.currentTimeMillis());
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequestDto body) {
        return ResponseEntity.ok(auth.register(body));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequestDto body) {
        return ResponseEntity.ok(auth.login(body));
    }
}
