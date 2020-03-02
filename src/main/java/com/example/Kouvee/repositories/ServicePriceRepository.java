package com.example.Kouvee.repositories;

import com.example.Kouvee.models.service_price.ServicePrice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicePriceRepository extends SoftDeleteRepository<ServicePrice, Long> {
}
