package com.example.Kouvee.models.service;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.service_price.ServicePrice;
import lombok.*;
import org.springframework.beans.BeanUtils;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "priceList")
public class Service extends BaseEntity<ServiceResponse> {
    @Column(name = ServiceConstant.NAME)
    private String name;

    @Column(name = ServiceConstant.TOTAL_SOLD)
    private long totalSold;

    @OneToMany(mappedBy = ServiceConstant.TABLE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ServicePrice> priceList;

    @Override
    public ServiceResponse toResponse() {
        ServiceResponse serviceResponse = ServiceResponse.builder().name(getName()).priceList(new ArrayList<>()).build();
        BeanUtils.copyProperties(this, serviceResponse, "priceList");
        if(getPriceList() != null){
            getPriceList().forEach(servicePrice -> serviceResponse.getPriceList().add(servicePrice.toResponse()));
        }
        return serviceResponse;
    }
    public ServiceResponse toResponseWithoutPriceList() {
        ServiceResponse serviceResponse = ServiceResponse.builder().name(getName()).priceList(new ArrayList<>()).build();
        BeanUtils.copyProperties(this, serviceResponse, "priceList");
        return serviceResponse;
    }
}
