package com.example.Kouvee.repositories;

import com.example.Kouvee.models.procurement.Procurement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcurementRepository extends JpaRepository<Procurement, Long> {
}
