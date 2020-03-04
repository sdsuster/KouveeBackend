package com.example.Kouvee.models.product;

import com.example.Kouvee.models.base.BaseResponse;
import com.example.Kouvee.models.supplier.Supplier;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponse extends BaseResponse {
    private String photoUrl;

    private String name;

    private double price;

    private long totalSold;

    private long stock;

    private long minimum;

    private String unit;

    private Supplier supplier;
}
