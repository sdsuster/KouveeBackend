package com.example.Kouvee.repositories;

import com.example.Kouvee.models.product_transaction.ProductTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductTransactionRepository extends SoftDeleteRepository<ProductTransaction, Long> {
}
