package com.jose.btg_fund_management_backend.auth.domain.ports.out;

import com.jose.btg_fund_management_backend.auth.domain.model.User;
import java.util.Optional;

public interface UserRepositoryPort {
    Optional<User> findByEmail(String email);
    Optional<User> findById(String id);
    User save(User user);
}
