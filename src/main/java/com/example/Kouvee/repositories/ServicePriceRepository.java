package com.example.Kouvee.repositories;

import com.example.Kouvee.models.service_price.ServicePrice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.stream.Stream;

public interface ServicePriceRepository extends SoftDeleteRepository<ServicePrice, Long> {
    Stream<ServicePrice> findAllByServiceIdAndDeletedAtIsNotNull(Long id);
    Stream<ServicePrice> findAllByServiceIdAndTypeIdAndDeletedAtNull(Long id, Long typeId);
    Long countByServiceIdAndTypeIdAndDeletedAtNull(Long serviceId, Long typeId);
}
