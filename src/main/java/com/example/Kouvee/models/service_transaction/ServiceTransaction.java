package com.example.Kouvee.models.service_transaction;

import com.example.Kouvee.models.detail_service_transaction.DetailServiceTransaction;
import com.example.Kouvee.models.transaction.Transaction;
import com.example.Kouvee.models.transaction.TransactionResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceTransaction extends Transaction<TransactionResponse> {

    @OneToMany(mappedBy = ServiceTransactionConstant.SERVICE_TRANSACTION_MAP_DETAIL)
    private List<DetailServiceTransaction> detailServiceTransactionList;

    @Override
    public TransactionResponse toResponse() {
        return null;
    }
}
