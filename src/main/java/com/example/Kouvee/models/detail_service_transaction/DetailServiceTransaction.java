package com.example.Kouvee.models.detail_service_transaction;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
        return null;
    }
}
