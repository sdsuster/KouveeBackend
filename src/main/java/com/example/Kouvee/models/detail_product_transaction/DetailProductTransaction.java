package com.example.Kouvee.models.detail_product_transaction;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProductTransaction extends BaseEntity<DetailProductTransactionResponse> {
    @Column(name = DetailProductTransactionConstant.TOTAL_ITEM)
    @NotNull
    @Positive(message = "Tidak boleh dibawah 1")
    private long totalItem;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private ProductTransaction productTransaction;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private Product product;

//    private Double postPrice;

    @Override
    public DetailProductTransactionResponse toResponse() {
        DetailProductTransactionResponse response = DetailProductTransactionResponse.builder().build();
        BeanUtils.copyProperties(this, response, "productTransaction");
        return response;
    }
}
