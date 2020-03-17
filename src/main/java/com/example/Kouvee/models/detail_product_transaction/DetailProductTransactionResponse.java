package com.example.Kouvee.models.detail_product_transaction;

import com.example.Kouvee.models.base.BaseResponse;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.CascadeType;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProductTransactionResponse extends BaseResponse {
    private long totalItem;

    private ProductTransaction productTransaction;

    private Product product;

}
