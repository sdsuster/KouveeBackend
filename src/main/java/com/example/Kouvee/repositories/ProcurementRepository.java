package com.example.Kouvee.repositories;

import com.example.Kouvee.models.procurement.Procurement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.stream.Stream;

public interface ProcurementRepository extends SoftDeleteRepository<Procurement, Long> {
}
