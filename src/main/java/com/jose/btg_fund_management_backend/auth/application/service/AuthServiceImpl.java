package com.jose.btg_fund_management_backend.auth.application.service;

import com.jose.btg_fund_management_backend.auth.domain.model.AuthRequest;
import com.jose.btg_fund_management_backend.auth.domain.model.AuthResponse;
import com.jose.btg_fund_management_backend.auth.domain.model.Role;
import com.jose.btg_fund_management_backend.auth.domain.model.User;
import com.jose.btg_fund_management_backend.auth.domain.ports.in.AuthService;
import com.jose.btg_fund_management_backend.auth.domain.ports.out.JwtTokenPort;
import com.jose.btg_fund_management_backend.auth.domain.ports.out.PasswordEncoderPort;
import com.jose.btg_fund_management_backend.auth.domain.ports.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final BigDecimal INITIAL_BALANCE = new BigDecimal("500000");

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final JwtTokenPort jwtTokenPort;

    @Override
    public AuthResponse login(AuthRequest request) {
        User user = userRepositoryPort.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoderPort.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtTokenPort.generateToken(user);
        return AuthResponse.builder().token(token).build();
    }

    @Override
    public AuthResponse register(User user) {
        if (userRepositoryPort.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // Apply default role if none
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            user.setRoles(Set.of(Role.USER));
        }

        // Assign initial balance of COP $500,000
        user.setBalance(INITIAL_BALANCE);

        user.setPassword(passwordEncoderPort.encode(user.getPassword()));

        User savedUser = userRepositoryPort.save(user);
        String token = jwtTokenPort.generateToken(savedUser);

        return AuthResponse.builder().token(token).build();
    }
}

