package com.example.Kouvee.models.service_price;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.service.Service;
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
public class ServicePrice extends BaseEntity<ServicePriceResponse> {
    @Column(name = ServicePriceConstant.PRICE)
    private double price;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinColumn(name = ServicePriceConstant.SERVICE_ID)
    private Service service;

    @ManyToOne(targetEntity = AnimalSize.class)
    private AnimalSize size;

    @ManyToOne(targetEntity = AnimalType.class)
    private AnimalType type;

    @Override
    public ServicePriceResponse toResponse() {
        ServicePriceResponse response = ServicePriceResponse.builder()
                .size(size.toResponse())
                .type(type.toResponse())
                .build();
        BeanUtils.copyProperties(this, response, "service");
        return response;
    }
}
