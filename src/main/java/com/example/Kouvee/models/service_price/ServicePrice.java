package com.example.Kouvee.models.service_price;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.service.Service;
import lombok.*;
import org.springframework.beans.BeanUtils;

import javax.persistence.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "service")
public class ServicePrice extends BaseEntity<ServicePriceResponse> {
    @Column(name = ServicePriceConstant.PRICE)
    private double price;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.ALL})
    @JoinColumn(name = ServicePriceConstant.SERVICE_ID)
    private Service service;

    @ManyToOne(targetEntity = AnimalSize.class)
    @JoinColumn(name = ServicePriceConstant.ANIMAL_SIZE_ID)
    private AnimalSize size;

    @ManyToOne(targetEntity = AnimalType.class)
    @JoinColumn(name = ServicePriceConstant.ANIMAL_TYPE_ID)
    private AnimalType type;

    @Override
    public ServicePriceResponse toResponse() {
        ServicePriceResponse response = ServicePriceResponse.builder()
                .service(service.toResponseWithoutPriceList())
                .size(size.toResponse())
                .type(type.toResponse())
                .build();
        BeanUtils.copyProperties(this, response, "service");
        return response;
    }
}
