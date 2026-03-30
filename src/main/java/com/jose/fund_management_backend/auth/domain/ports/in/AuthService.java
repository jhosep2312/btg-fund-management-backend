package com.jose.fund_management_backend.auth.domain.ports.in;

import com.jose.fund_management_backend.auth.domain.model.AuthRequest;
import com.jose.fund_management_backend.auth.domain.model.AuthResponse;
import com.jose.fund_management_backend.auth.domain.model.User;

public interface AuthService {
    AuthResponse login(AuthRequest request);
    AuthResponse register(User user);
}
