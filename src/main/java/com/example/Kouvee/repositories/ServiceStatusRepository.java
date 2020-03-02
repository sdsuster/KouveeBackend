package com.example.Kouvee.repositories;

import com.example.Kouvee.models.service_status.ServiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceStatusRepository extends JpaRepository<ServiceStatus, Long> {
}
