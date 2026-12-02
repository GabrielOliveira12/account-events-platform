package com.project.transaction_history_service.infrastructure.out.persistence;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpringDataTransactionHistoryRepository extends MongoRepository<TransactionHistoryDocument, String> { }
