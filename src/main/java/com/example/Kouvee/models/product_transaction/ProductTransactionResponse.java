package com.example.Kouvee.models.product_transaction;

import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.example.Kouvee.models.detail_product_transaction.DetailProductTransactionResponse;
import com.example.Kouvee.models.transaction.TransactionResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductTransactionResponse extends TransactionResponse {

    private List<DetailProductTransactionResponse> detailProductTransactionList;
}
