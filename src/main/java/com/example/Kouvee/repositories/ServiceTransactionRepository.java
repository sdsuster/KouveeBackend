package com.example.Kouvee.repositories;

import com.example.Kouvee.models.product_transaction.ProductTransaction;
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
//    @Query("SELECT s.name as name, " +
//            "sum(total_item*p.price) as harga " +
//            "FROM DetailProductTransaction dpt " +
//            "join kouvee.service_price p on p.id = dpt.service_price_id " +
//            "join kouvee.service s on s.id = p.service_id " +
//            "join kouvee.service_transaction pt on pt.id = dpt.service_transaction_id " +
//            "where pt.total_payment > 0 " +
//            "group by service_price_id;")
}
