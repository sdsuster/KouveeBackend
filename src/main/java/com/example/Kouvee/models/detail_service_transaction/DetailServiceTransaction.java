package com.example.Kouvee.models.detail_service_transaction;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.example.Kouvee.models.detail_product_transaction.DetailProductTransactionResponse;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransactionResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailServiceTransaction extends BaseEntity<DetailServiceTransactionResponse> {

    @Column(name = DetailServiceTransactionConstant.TOTAL_ITEM)
    private long totalItem;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private ServiceTransaction serviceTransaction;

    @ManyToOne
    private ServicePrice servicePrice;

    //    private Double postPrice;
    
    @Override
    public DetailServiceTransactionResponse toResponse() {
        DetailServiceTransactionResponse detailProductTransactionResponse = DetailServiceTransactionResponse.builder().build();
        detailProductTransactionResponse.setServicePrice(getServicePrice().toResponse());
        BeanUtils.copyProperties(this, detailProductTransactionResponse, "serviceTransaction", "servicePrice");
        return detailProductTransactionResponse;
    }
}
