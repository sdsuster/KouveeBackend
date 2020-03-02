package com.example.Kouvee.models.product;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.supplier.Supplier;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.validation.constraints.NotNull;


@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product extends BaseEntity<ProductResponse> {

    @Column(name = ProductConstant.PHOTO)
    private String photoUrl;

    @Column(name = ProductConstant.NAME)
    @NotNull
    private String name;

    @Column(name = ProductConstant.PRICE)
    @NotNull
    private double price;

    @Column(name = ProductConstant.TOTALSOLD)
    private long totalSold;

    @Column(name = ProductConstant.STOCK)
    @NotNull
    private long stock;

    @Column(name = ProductConstant.MINIMUM)
    @NotNull
    private long minimum;

    @Column(name = ProductConstant.UNIT)
    private String unit;

    @ManyToOne()
    private Supplier supplier;
    @Override
    public ProductResponse toResponse() {
        ProductResponse response = new ProductResponse();
        BeanUtils.copyProperties(this, response);
        return response;
    }
}
