package com.example.Kouvee.repositories;

import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetailProductTransactionRepository extends JpaRepository<DetailProductTransaction, Long> {
}
