package com.example.Kouvee.repositories;

import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.stream.Stream;

public interface DetailProcurementRepository  extends SoftDeleteRepository<DetailProcurement, Long> {
    Stream<DetailProcurement> findByProcurementId(Long id);
    DetailProcurement findByProductIdAndProcurementId(Long productId, Long procurementId);
}
