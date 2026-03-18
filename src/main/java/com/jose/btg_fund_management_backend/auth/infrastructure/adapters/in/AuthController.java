package com.jose.btg_fund_management_backend.auth.infrastructure.adapters.in;

import com.jose.btg_fund_management_backend.auth.domain.model.AuthRequest;
import com.jose.btg_fund_management_backend.auth.domain.model.AuthResponse;
import com.jose.btg_fund_management_backend.auth.domain.model.User;
import com.jose.btg_fund_management_backend.auth.domain.ports.in.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody User request) {
        return ResponseEntity.ok(authService.register(request));
    }
}
