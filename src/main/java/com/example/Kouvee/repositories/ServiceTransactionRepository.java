package com.example.Kouvee.repositories;

import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.report.MonthlyTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;

public interface ServiceTransactionRepository extends SoftDeleteRepository<ServiceTransaction, Long> {
    List<ServiceTransaction> findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(String keyword);
    Page<ServiceTransaction> findAllByNoContainingIgnoreCaseAndDeletedAtIsNull(String keyword, Pageable pageable);
    List<ServiceTransaction> findAllByMemberIdAndDeletedAtIsNull(long id);
    List<ServiceTransaction> findAllByCreatedGreaterThanEqualAndCreatedLessThanEqualAndMemberIdAndDeletedAtIsNull(Date start, Date end, long id);
//
    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction( concat(dst.servicePrice.service.name, ' ', dst.servicePrice.type.name, ' ', dst.servicePrice.size.name) , sum(dst.totalItem*dst.servicePrice.price)) " +
            "FROM DetailServiceTransaction dst " +
            "where dst.serviceTransaction.totalPayment > 0 " +
                "AND dst.deletedAt is null "+
                "AND dst.created >= :s " +
                "AND dst.created < :e " +
            "GROUP BY dst.servicePrice.id")
    List<MonthlyTransaction> getMonthlyReport(Date s, Date e);
    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction( concat(dst.servicePrice.service.name, ' ', dst.servicePrice.type.name, ' ', dst.servicePrice.size.name) , sum(dst.totalItem)) " +
            "FROM DetailServiceTransaction dst " +
            "where dst.serviceTransaction.totalPayment > 0 " +
            "AND dst.deletedAt is null "+
            "AND dst.created >= :s " +
            "AND dst.created < :e " +
            "GROUP BY dst.servicePrice.id")
    List<MonthlyTransaction> getMonthlyPopular(Date s, Date e);

    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction( '' , COALESCE(sum(dst.serviceTransaction.total), 0) ) " +
            "FROM DetailServiceTransaction dst " +
            "where dst.serviceTransaction.totalPayment > 0 " +
            "AND dst.deletedAt is null "+
            "AND dst.created >= :s " +
            "AND dst.created < :e ")
    MonthlyTransaction getMonthlyIncome(Date s, Date e);


    List<ServiceTransaction> findAllByMember_IdAndCreatedGreaterThanEqualAndCreatedLessThanEqualAndDeletedAtIsNull(long id, Date s, Date e);
    List<ServiceTransaction> findAllByMember_IdAndDeletedAtIsNull(long id);
}
