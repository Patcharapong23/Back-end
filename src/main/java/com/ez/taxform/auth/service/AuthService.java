package com.ez.taxform.auth.service;

import com.ez.taxform.auth.dto.AuthResponse;
import com.ez.taxform.auth.dto.LoginRequestDto;
import com.ez.taxform.auth.dto.RegisterRequestDto;
import com.ez.taxform.model.User;
import com.ez.taxform.repo.UserRepository;
import com.ez.taxform.security.JwtTokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtTokenService jwt;

    public AuthService(UserRepository userRepo, PasswordEncoder encoder, JwtTokenService jwt) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    @Transactional
    public AuthResponse register(RegisterRequestDto r) {
        String userName = safe(r.getUserName());
        String email = safe(r.getEmail()).toLowerCase();

        if (userRepo.existsByUserName(userName)) {
            throw new IllegalArgumentException("username already used");
        }
        if (userRepo.existsByEmail(email)) {
            throw new IllegalArgumentException("email already used");
        }

        User u = new User();
        u.setUserName(userName);
        u.setFullName(safe(r.getFullName()));
        u.setEmail(email);
        u.setPassword(encoder.encode(safe(r.getPassword())));
        u = userRepo.save(u);

        String subject = notBlank(u.getUserName()) ? u.getUserName() : u.getEmail();

        String token = jwt.generateToken(
                subject,
                Map.of(
                        "email", u.getEmail(),
                        "name", u.getFullName(),
                        "userName", subject));

        return new AuthResponse(token, u.getUserName(), u.getFullName(), u.getEmail());
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequestDto r) {
        String userOrEmail = safe(r.getUserName());

        Optional<User> byUser = userRepo.findByUserName(userOrEmail);
        User u = byUser.orElseGet(() -> userRepo.findByEmail(userOrEmail)
                .orElseThrow(() -> new IllegalArgumentException("user not found")));

        if (!encoder.matches(safe(r.getPassword()), u.getPassword())) {
            throw new IllegalArgumentException("invalid credentials");
        }

        String subject = notBlank(u.getUserName()) ? u.getUserName() : u.getEmail();

        String token = jwt.generateToken(
                subject,
                Map.of(
                        "email", u.getEmail(),
                        "name", u.getFullName(),
                        "userName", subject));

        return new AuthResponse(token, u.getUserName(), u.getFullName(), u.getEmail());
    }

    private static String safe(String v) {
        return v == null ? "" : v.trim();
    }

    private static boolean notBlank(String s) {
        return s != null && !s.trim().isEmpty();
    }
}
