package com.example.Kouvee.models.cart;

import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product.ProductResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.validation.constraints.PositiveOrZero;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProductCartResponse {
    Long id;

    Long totalItem;

    ProductResponse product;
}
