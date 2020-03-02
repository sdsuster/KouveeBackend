package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.service_status.ServiceStatus;
import com.example.Kouvee.models.service_status.ServiceStatusResponse;
import com.example.Kouvee.services.ServiceStatusService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class ServiceStatusServiceImpl implements ServiceStatusService {
    @Override
    public ServiceStatusResponse find(Long id) {
        return null;
    }

    @Override
    public ServiceStatusResponse delete(Long id) {
        return null;
    }

    @Override
    public ServiceStatusResponse store(ServiceStatus obj) {
        return null;
    }

    @Override
    public ServiceStatusResponse update(Long id, ServiceStatus obj) {
        return null;
    }

    @Override
    public List<ServiceStatusResponse> all() {
        return null;
    }

    @Override
    public List<ServiceStatusResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<ServiceStatusResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
