package com.example.Kouvee.models.cart;

import com.example.Kouvee.models.product.ProductResponse;
import com.example.Kouvee.models.service_price.ServicePriceResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailServiceCartResponse {
    Long id;

    Long totalItem;

    ServicePriceResponse servicePrice;
}
