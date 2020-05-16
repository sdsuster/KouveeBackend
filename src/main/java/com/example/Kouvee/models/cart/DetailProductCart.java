package com.example.Kouvee.models.cart;

import com.example.Kouvee.models.detail_producrement.DetailProcurementResponse;
import com.example.Kouvee.models.product.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.*;
import javax.validation.constraints.PositiveOrZero;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProductCart {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;

    @Column
    @PositiveOrZero
    Long totalItem;

    @ManyToOne(targetEntity = Product.class)
    Product product;

    @ManyToOne(targetEntity = ProductCart.class, fetch = FetchType.LAZY)
    ProductCart productCart;

    public DetailProductCartResponse toResponse(){
        DetailProductCartResponse  res = DetailProductCartResponse.builder().product(product.toResponse()).build();
        BeanUtils.copyProperties(this, res, "productCart");
        res.id = getId();
        return res;
    }
}
