package com.example.Kouvee.models.detail_producrement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProcurementRequest{
    private Long totalItem;

    private Long procurement;

    private Long product;

}
