package com.example.Kouvee.repositories;

import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.report.MonthlyTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

public interface ProcurementRepository extends SoftDeleteRepository<Procurement, Long> {
    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction('' ,COALESCE( sum(dp.totalItem*dp.priceAtTime),0)) " +
            "FROM DetailProcurement dp " +

            "where dp.procurement.noPO is not null " +
            "AND dp.procurement.deletedAt is null "+
            "AND dp.created >= :s " +
            "AND dp.created < :e ")
    MonthlyTransaction getMonthlyReport(Date s, Date e);
    @Query("SELECT new com.example.Kouvee.models.report.MonthlyTransaction(dp.product.name ,COALESCE( sum(dp.totalItem*dp.priceAtTime),0)) " +
            "FROM DetailProcurement dp " +

            "where dp.procurement.noPO is not null " +
            "AND dp.procurement.deletedAt is null "+
            "AND dp.created >= :s " +
            "AND dp.created < :e "+
            "GROUP BY  dp.product.id")
    List<MonthlyTransaction> getMonthlyDetailReport(Date s, Date e);
}
