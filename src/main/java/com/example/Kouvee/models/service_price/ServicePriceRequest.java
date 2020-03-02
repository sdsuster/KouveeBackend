package com.example.Kouvee.models.service_price;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServicePriceRequest{
    private double price;

    private Long service;

    private Long size;

    private Long type;

}
