package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransactionResponse;
import com.example.Kouvee.services.ServiceTransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class ServiceTransactionServiceImpl implements ServiceTransactionService {
    @Override
    public ServiceTransactionResponse find(Long id) {
        return null;
    }

    @Override
    public ServiceTransactionResponse delete(Long id) {
        return null;
    }

    @Override
    public ServiceTransactionResponse store(ServiceTransaction obj) {
        return null;
    }

    @Override
    public ServiceTransactionResponse update(Long id, ServiceTransaction obj) {
        return null;
    }

    @Override
    public List<ServiceTransactionResponse> all() {
        return null;
    }

    @Override
    public List<ServiceTransactionResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<ServiceTransactionResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
