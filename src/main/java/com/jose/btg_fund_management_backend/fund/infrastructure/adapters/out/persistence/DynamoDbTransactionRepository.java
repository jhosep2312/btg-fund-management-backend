package com.jose.btg_fund_management_backend.fund.infrastructure.adapters.out.persistence;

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
import java.util.Optional;

@Repository
public class DynamoDbTransactionRepository {

    private final DynamoDbTable<DynamoDbTransactionEntity> transactionTable;

    public DynamoDbTransactionRepository(DynamoDbEnhancedClient enhancedClient) {
        this.transactionTable = enhancedClient.table("transactions", TableSchema.fromBean(DynamoDbTransactionEntity.class));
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

    public void save(DynamoDbTransactionEntity entity) {
        transactionTable.putItem(entity);
    }

    public List<DynamoDbTransactionEntity> findByUserId(String userId) {
        DynamoDbIndex<DynamoDbTransactionEntity> userIndex = transactionTable.index("userId-index");
        return userIndex.query(QueryConditional.keyEqualTo(Key.builder().partitionValue(userId).build()))
                .stream()
                .flatMap(page -> page.items().stream())
                .toList();
    }
}
