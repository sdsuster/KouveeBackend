package com.example.Kouvee.models.service_transaction;

import com.example.Kouvee.models.detail_product_transaction.DetailProductTransactionResponse;
import com.example.Kouvee.models.detail_service_transaction.DetailServiceTransactionResponse;
import com.example.Kouvee.models.transaction.TransactionResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceTransactionResponse extends TransactionResponse {
    private List<DetailServiceTransactionResponse> detailServiceTransactionList;
    private Boolean done;
}
