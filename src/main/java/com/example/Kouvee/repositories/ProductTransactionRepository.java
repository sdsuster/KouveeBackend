package com.example.Kouvee.repositories;

import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.report.MonthlyTransaction;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface ProductTransactionRepository extends SoftDeleteRepository<ProductTransaction, Long> {
    List<ProductTransaction> findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(String keyword);
    Page<ProductTransaction> findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(String keyword, Pageable pageable);
    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction( dpt.product.name, sum(dpt.totalItem*dpt.product.price)) " +
            "FROM DetailProductTransaction dpt " +
            "where dpt.productTransaction.totalPayment > 0 " +
                "AND dpt.created >= :s " +
                "AND dpt.created < :e " +
            "GROUP BY dpt.product.id")
    List<MonthlyTransaction> getMonthlyReport(Date s, Date e);

}
