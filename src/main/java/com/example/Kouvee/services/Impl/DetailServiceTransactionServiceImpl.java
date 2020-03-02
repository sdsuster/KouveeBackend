package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.detail_service_transaction.DetailServiceTransaction;
import com.example.Kouvee.models.detail_service_transaction.DetailServiceTransactionResponse;
import com.example.Kouvee.services.DetailServiceTransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class DetailServiceTransactionServiceImpl implements DetailServiceTransactionService {
    @Override
    public DetailServiceTransactionResponse find(Long id) {
        return null;
    }

    @Override
    public DetailServiceTransactionResponse delete(Long id) {
        return null;
    }

    @Override
    public DetailServiceTransactionResponse store(DetailServiceTransaction obj) {
        return null;
    }

    @Override
    public DetailServiceTransactionResponse update(Long id, DetailServiceTransaction obj) {
        return null;
    }

    @Override
    public List<DetailServiceTransactionResponse> all() {
        return null;
    }

    @Override
    public List<DetailServiceTransactionResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<DetailServiceTransactionResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
