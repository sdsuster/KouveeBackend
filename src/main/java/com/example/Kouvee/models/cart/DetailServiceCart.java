package com.example.Kouvee.models.cart;

import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.service_price.ServicePrice;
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
public class DetailServiceCart {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    Long id;

    @Column
    @PositiveOrZero
    Long totalItem;

    @ManyToOne(targetEntity = ServicePrice.class)
    ServicePrice servicePrice;

    @ManyToOne(targetEntity = ServiceCart.class, fetch = FetchType.LAZY)
    ServiceCart serviceCart;

    public DetailServiceCartResponse toResponse(){
        DetailServiceCartResponse  res = DetailServiceCartResponse.builder().servicePrice(servicePrice.toResponse()).build();
        BeanUtils.copyProperties(this, res, "serviceCart");
        res.id = getId();
        return res;
    }
}
