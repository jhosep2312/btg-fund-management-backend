package com.jose.fund_management_backend.fund.infrastructure.repository.dynamoDb;

import com.jose.fund_management_backend.fund.infrastructure.repository.dynamoDb.entity.FundEntityDynamoDb;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import java.util.List;
import java.util.Optional;

@Repository
public class FundRepositoryDynamoDb {

    private final DynamoDbTable<FundEntityDynamoDb> fundTable;

    public FundRepositoryDynamoDb(DynamoDbEnhancedClient enhancedClient) {
        this.fundTable = enhancedClient.table("funds", TableSchema.fromBean(FundEntityDynamoDb.class));
    }

    @PostConstruct
    public void createTableIfNotExists() {
        try {
            fundTable.describeTable();
        } catch (Exception e) {
            fundTable.createTable();
        }
    }

    public void save(FundEntityDynamoDb entity) {
        fundTable.putItem(entity);
    }

    public Optional<FundEntityDynamoDb> findById(String id) {
        return Optional.ofNullable(fundTable.getItem(Key.builder().partitionValue(id).build()));
    }

    public List<FundEntityDynamoDb> findAll() {
        return fundTable.scan().items().stream().toList();
    }
}
