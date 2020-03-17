package com.example.Kouvee.models.detail_producrement;

import com.example.Kouvee.models.base.BaseResponse;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.procurement.ProcurementResponse;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product.ProductResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailProcurementResponse extends BaseResponse {

    private long totalItem;

    private Double priceAtTime;

    private ProcurementResponse procurement;

    private ProductResponse product;
}
