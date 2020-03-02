package com.example.Kouvee.models.product_transaction;

import com.example.Kouvee.models.transaction.TransactionRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductTransactionRequest extends TransactionRequest {

    private List<Long> detailProductTransactionList;

}
