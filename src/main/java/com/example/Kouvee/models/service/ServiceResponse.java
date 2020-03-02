package com.example.Kouvee.models.service;


import com.example.Kouvee.models.base.BaseResponse;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_price.ServicePriceResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ServiceResponse extends BaseResponse {

    private String name;

    private long totalSold;

    private List<ServicePriceResponse> priceList;
}
