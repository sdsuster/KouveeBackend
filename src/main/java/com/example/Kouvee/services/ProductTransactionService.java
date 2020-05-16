package com.example.Kouvee.services;

import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransactionRequest;
import com.example.Kouvee.models.product_transaction.ProductTransactionResponse;
import com.example.Kouvee.models.report.MonthlyTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.models.user.User;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductTransactionService extends BaseService<ProductTransactionRequest, ProductTransaction> {
    ProductTransaction pay(long id, long total, long discount, User cashier);
}
