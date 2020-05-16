package com.example.Kouvee.services;

import com.example.Kouvee.models.service.ServiceRequest;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransactionRequest;
import com.example.Kouvee.models.service_transaction.ServiceTransactionResponse;
import com.example.Kouvee.models.user.User;

public interface ServiceTransactionService extends BaseService<ServiceTransactionRequest, ServiceTransaction> {
    ServiceTransaction pay(long id, long total, long discount, User cashier);
}
