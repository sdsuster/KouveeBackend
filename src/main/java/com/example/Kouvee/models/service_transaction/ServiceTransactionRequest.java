package com.example.Kouvee.models.service_transaction;

import com.example.Kouvee.models.transaction.TransactionRequest;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceTransactionRequest extends TransactionRequest {

    private List<Long> detailServiceTransactionList;

}
