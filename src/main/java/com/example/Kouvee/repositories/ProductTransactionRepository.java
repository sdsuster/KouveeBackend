package com.example.Kouvee.repositories;

import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.report.MonthlyTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ProductTransactionRepository extends SoftDeleteRepository<ProductTransaction, Long> {
    List<ProductTransaction> findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(String keyword);
    Page<ProductTransaction> findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(String keyword, Pageable pageable);
    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction( dpt.product.name, sum(dpt.totalItem*dpt.product.price)) " +
            "FROM DetailProductTransaction dpt " +
            "where dpt.productTransaction.totalPayment > 0 " +
            "AND dpt.deletedAt is null "+
            "AND dpt.created >= :s " +
            "AND dpt.created < :e " +
            "GROUP BY dpt.product.id")
    List<MonthlyTransaction> getMonthlyReport(Date s, Date e);
    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction( dpt.product.name, sum(dpt.totalItem)) " +
            "FROM DetailProductTransaction dpt " +
            "where dpt.productTransaction.totalPayment > 0 " +
            "AND dpt.deletedAt is null "+
            "AND dpt.created >= :s " +
            "AND dpt.created < :e " +
            "GROUP BY dpt.product.id")
    List<MonthlyTransaction> getMonthlyPopular(Date s, Date e);
    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction( '', COALESCE( sum(dpt.productTransaction.total), 0)) " +
            "FROM DetailProductTransaction dpt " +
            "where dpt.productTransaction.totalPayment > 0 " +
            "AND dpt.deletedAt is null "+
            "AND dpt.created >= :s " +
            "AND dpt.created < :e ")
    Optional<MonthlyTransaction> getMonthlyTotal(Date s, Date e);


    List<ProductTransaction> findAllByMember_IdAndCreatedGreaterThanEqualAndCreatedLessThanEqualAndDeletedAtIsNull(long id, Date s, Date e);
    List<ProductTransaction> findAllByMember_IdAndDeletedAtIsNull(long id);

}
