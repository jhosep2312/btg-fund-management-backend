package com.jose.btg_fund_management_backend.auth.infrastructure.adapters.out.persistence;

import com.jose.btg_fund_management_backend.auth.domain.model.User;
import com.jose.btg_fund_management_backend.auth.domain.ports.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final DynamoDbUserRepository dynamoDbUserRepository;

    @Override
    public Optional<User> findByEmail(String email) {
        return dynamoDbUserRepository.findByEmail(email).map(this::toDomain);
    }

    @Override
    public Optional<User> findById(String id) {
        return dynamoDbUserRepository.findById(id).map(this::toDomain);
    }

    @Override
    public User save(User user) {
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(java.util.UUID.randomUUID().toString());
        }
        DynamoDbUserEntity entity = toEntity(user);
        dynamoDbUserRepository.save(entity);
        return toDomain(entity);
    }

    private User toDomain(DynamoDbUserEntity entity) {
        return User.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .roles(entity.getRoles())
                .balance(entity.getBalance())
                .build();
    }

    private DynamoDbUserEntity toEntity(User user) {
        return DynamoDbUserEntity.builder()
                .id(user.getId())
                .email(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRoles())
                .balance(user.getBalance())
                .build();
    }
}
