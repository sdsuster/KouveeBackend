package com.example.Kouvee.models.detail_product_transaction;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProductTransaction extends BaseEntity<DetailProductTransactionResponse> {
    @Column(name = DetailProductTransactionConstant.TOTAL_ITEM)
    private long totalItem;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private ProductTransaction productTransaction;

    @ManyToOne
    private Product product;

//    private Double postPrice;

    @Override
    public DetailProductTransactionResponse toResponse() {
        return null;
    }
}
