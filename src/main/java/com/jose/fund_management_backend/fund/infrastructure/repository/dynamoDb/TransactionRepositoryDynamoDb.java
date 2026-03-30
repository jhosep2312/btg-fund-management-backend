package com.jose.fund_management_backend.fund.infrastructure.repository.dynamoDb;

import com.jose.fund_management_backend.fund.infrastructure.repository.dynamoDb.entity.TransactionEntityDynamoDb;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbIndex;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.EnhancedGlobalSecondaryIndex;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;
import software.amazon.awssdk.services.dynamodb.model.Projection;
import software.amazon.awssdk.services.dynamodb.model.ProjectionType;

import java.util.List;

@Repository
public class TransactionRepositoryDynamoDb {

    private final DynamoDbTable<TransactionEntityDynamoDb> transactionTable;

    public TransactionRepositoryDynamoDb(DynamoDbEnhancedClient enhancedClient) {
        this.transactionTable = enhancedClient.table("transactions", TableSchema.fromBean(TransactionEntityDynamoDb.class));
    }

    @PostConstruct
    public void createTableIfNotExists() {
        try {
            transactionTable.describeTable();
        } catch (Exception e) {
            transactionTable.createTable(builder -> builder
                    .globalSecondaryIndices(EnhancedGlobalSecondaryIndex.builder()
                            .indexName("userId-index")
                            .projection(Projection.builder().projectionType(ProjectionType.ALL).build())
                            .build()));
        }
    }

    public void save(TransactionEntityDynamoDb entity) {
        transactionTable.putItem(entity);
    }

    public List<TransactionEntityDynamoDb> findByUserId(String userId) {
        DynamoDbIndex<TransactionEntityDynamoDb> userIndex = transactionTable.index("userId-index");
        return userIndex.query(QueryConditional.keyEqualTo(Key.builder().partitionValue(userId).build()))
                .stream()
                .flatMap(page -> page.items().stream())
                .toList();
    }
}
