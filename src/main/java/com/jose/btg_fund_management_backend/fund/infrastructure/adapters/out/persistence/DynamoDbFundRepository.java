package com.jose.btg_fund_management_backend.fund.infrastructure.adapters.out.persistence;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import java.util.List;
import java.util.Optional;

@Repository
public class DynamoDbFundRepository {

    private final DynamoDbTable<DynamoDbFundEntity> fundTable;

    public DynamoDbFundRepository(DynamoDbEnhancedClient enhancedClient) {
        this.fundTable = enhancedClient.table("funds", TableSchema.fromBean(DynamoDbFundEntity.class));
    }

    @PostConstruct
    public void createTableIfNotExists() {
        try {
            fundTable.describeTable();
        } catch (Exception e) {
            fundTable.createTable();
        }
    }

    public void save(DynamoDbFundEntity entity) {
        fundTable.putItem(entity);
    }

    public Optional<DynamoDbFundEntity> findById(String id) {
        return Optional.ofNullable(fundTable.getItem(Key.builder().partitionValue(id).build()));
    }

    public List<DynamoDbFundEntity> findAll() {
        return fundTable.scan().items().stream().toList();
    }
}
