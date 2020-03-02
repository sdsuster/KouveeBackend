package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.example.Kouvee.models.detail_product_transaction.DetailProductTransactionResponse;
import com.example.Kouvee.services.DetailProductTransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class DetailProductTransactionServiceImpl implements DetailProductTransactionService {
    @Override
    public DetailProductTransactionResponse find(Long id) {
        return null;
    }

    @Override
    public DetailProductTransactionResponse delete(Long id) {
        return null;
    }

    @Override
    public DetailProductTransactionResponse store(DetailProductTransaction obj) {
        return null;
    }

    @Override
    public DetailProductTransactionResponse update(Long id, DetailProductTransaction obj) {
        return null;
    }

    @Override
    public List<DetailProductTransactionResponse> all() {
        return null;
    }

    @Override
    public List<DetailProductTransactionResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<DetailProductTransactionResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
