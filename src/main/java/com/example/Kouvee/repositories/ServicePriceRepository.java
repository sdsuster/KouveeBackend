package com.example.Kouvee.repositories;

import com.example.Kouvee.models.service_price.ServicePrice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.stream.Stream;

public interface ServicePriceRepository extends SoftDeleteRepository<ServicePrice, Long> {
    Stream<ServicePrice> findAllByServiceIdAndDeletedAtIsNotNull(Long id);
    Stream<ServicePrice> findAllByServiceIdAndTypeIdAndDeletedAtNull(Long id, Long typeId);
    Stream<ServicePrice> findAllByTypeIdAndSizeIdAndDeletedAtIsNull(Long animalTypeId, Long animalSizeId);
    Page<ServicePrice> findByDeletedAtIsNullAndTypeDeletedAtNullAndSizeDeletedAtNullAndServiceDeletedAtNull(Pageable pageable);
    Long countByServiceIdAndTypeIdAndDeletedAtNull(Long serviceId, Long typeId);
    Page<ServicePrice> findAllByTypeIdAndSizeIdAndDeletedAtIsNull(Long animalTypeId, Long animalSizeId, Pageable pageable);
    Page<ServicePrice> findAllByServiceNameContainsAndTypeIdAndSizeIdAndDeletedAtNullAndTypeDeletedAtNullAndSizeDeletedAtNullAndServiceDeletedAtNull(String string, Long animalTypeId, Long animalSizeId, Pageable pageable);
}
