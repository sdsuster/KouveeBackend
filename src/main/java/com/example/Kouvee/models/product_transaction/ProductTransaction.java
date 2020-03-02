package com.example.Kouvee.models.product_transaction;

import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.example.Kouvee.models.transaction.Transaction;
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
public class ProductTransaction extends Transaction<ProductTransactionResponse> {

    @OneToMany(mappedBy = ProductTransactionConstant.PRODUCT_TRANSACTION_MAP_DETAIL)
    private List<DetailProductTransaction> detailProductTransactionList;

    @Override
    public ProductTransactionResponse toResponse() {
        return null;
    }
}
