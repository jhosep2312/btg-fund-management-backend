package com.jose.btg_fund_management_backend.auth.infrastructure.adapters.out.persistence;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbIndex;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

import java.util.Optional;

@Repository
public class DynamoDbUserRepository {

    private final DynamoDbTable<DynamoDbUserEntity> userTable;

    public DynamoDbUserRepository(DynamoDbEnhancedClient enhancedClient) {
        this.userTable = enhancedClient.table("users", TableSchema.fromBean(DynamoDbUserEntity.class));
    }

    @PostConstruct
    public void createTableIfNotExists() {
        try {
            userTable.describeTable();
        } catch (Exception e) {
            userTable.createTable();
        }
    }

    public void save(DynamoDbUserEntity entity) {
        userTable.putItem(entity);
    }

    public Optional<DynamoDbUserEntity> findById(String id) {
        return Optional.ofNullable(userTable.getItem(Key.builder().partitionValue(id).build()));
    }

    public Optional<DynamoDbUserEntity> findByEmail(String email) {
        DynamoDbIndex<DynamoDbUserEntity> emailIndex = userTable.index("email-index");
        
        return emailIndex.query(QueryConditional.keyEqualTo(Key.builder().partitionValue(email).build()))
                .stream()
                .flatMap(page -> page.items().stream())
                .findFirst();
    }
}
