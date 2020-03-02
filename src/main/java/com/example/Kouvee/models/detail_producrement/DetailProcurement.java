package com.example.Kouvee.models.detail_producrement;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.product.Product;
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
public class DetailProcurement extends BaseEntity<DetailProcurementResponse> {
    @Column(name = DetailProcurementConstant.TOTAL_ITEM)
    private long totalItem;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.ALL})
    @JoinColumn
    private Procurement procurement;

    @ManyToOne(fetch = FetchType.EAGER)
    private Product product;

    @Override
    public DetailProcurementResponse toResponse() {
        return null;
    }
}
