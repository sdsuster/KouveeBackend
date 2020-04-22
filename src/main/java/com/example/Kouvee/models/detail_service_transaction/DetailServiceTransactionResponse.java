package com.example.Kouvee.models.detail_service_transaction;

import com.example.Kouvee.models.base.BaseResponse;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_price.ServicePriceResponse;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import lombok.Builder;
import lombok.Data;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;

@Builder
@Data
public class DetailServiceTransactionResponse extends BaseResponse {
    private long totalItem;

    private ServicePriceResponse servicePrice;
}
