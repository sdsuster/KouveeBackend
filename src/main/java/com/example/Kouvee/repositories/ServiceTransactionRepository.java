package com.example.Kouvee.repositories;

import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceTransactionRepository extends SoftDeleteRepository<ServiceTransaction, Long> {
}
