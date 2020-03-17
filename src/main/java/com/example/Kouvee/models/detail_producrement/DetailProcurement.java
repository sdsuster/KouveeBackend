package com.example.Kouvee.models.detail_producrement;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.product.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProcurement extends BaseEntity<DetailProcurementResponse> {
    @Column(name = DetailProcurementConstant.TOTAL_ITEM)
    private long totalItem;

    @Column(name = DetailProcurementConstant.PRICE_AT_TIME)
    private Double priceAtTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn
    private Procurement procurement;

    @ManyToOne(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private Product product;

    @Override
    public DetailProcurementResponse toResponse() {
        DetailProcurementResponse detailProcurementResponse = DetailProcurementResponse.builder()
                .product(product.toResponse())
                .procurement(procurement.toResponse())
                .build();
        BeanUtils.copyProperties(this, detailProcurementResponse, "procurement", "product");
        return detailProcurementResponse;
    }
}
