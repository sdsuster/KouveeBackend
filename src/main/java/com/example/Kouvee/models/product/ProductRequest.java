package com.example.Kouvee.models.product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest{
    private String name;

    private double price;

    private long minimum;

    private String unit;

    private Long supplier;
}
