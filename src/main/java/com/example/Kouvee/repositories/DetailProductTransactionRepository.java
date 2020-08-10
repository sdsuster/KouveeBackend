package com.example.Kouvee.repositories;

import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface DetailProductTransactionRepository extends JpaRepository<DetailProductTransaction, Long> {
    @Modifying
    @Query("DELETE FROM DetailProductTransaction d WHERE d.id=:id")
    void deleteById_(long id);
}
