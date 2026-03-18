package com.jose.btg_fund_management_backend.auth.domain.ports.out;

import com.jose.btg_fund_management_backend.auth.domain.model.User;

public interface JwtTokenPort {
    String generateToken(User user);
    String extractUsername(String token);
    boolean validateToken(String token);
}
