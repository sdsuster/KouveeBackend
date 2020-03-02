package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransactionResponse;
import com.example.Kouvee.services.ProductTransactionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public class ProductTransactionServiceImpl implements ProductTransactionService {
    @Override
    public ProductTransactionResponse find(Long id) {
        return null;
    }

    @Override
    public ProductTransactionResponse delete(Long id) {
        return null;
    }

    @Override
    public ProductTransactionResponse store(ProductTransaction obj) {
        return null;
    }

    @Override
    public ProductTransactionResponse update(Long id, ProductTransaction obj) {
        return null;
    }

    @Override
    public List<ProductTransactionResponse> all() {
        return null;
    }

    @Override
    public List<ProductTransactionResponse> searchByKeyword(String keyword) {
        return null;
    }

    @Override
    public Page<ProductTransactionResponse> pagination(Pageable pageable, String keyword) {
        return null;
    }
}
