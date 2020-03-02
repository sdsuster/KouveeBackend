package com.example.Kouvee.models.service;

import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.service_price.ServicePrice;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Service extends BaseEntity<ServiceResponse> {
    @Column(name = ServiceConstant.NAME)
    private String name;

    @Column(name = ServiceConstant.TOTAL_SOLD)
    private long totalSold;

    @OneToMany(mappedBy = ServiceConstant.TABLE, fetch = FetchType.EAGER)
    private List<ServicePrice> priceList;

    @Override
    public ServiceResponse toResponse() {
        ServiceResponse serviceResponse = ServiceResponse.builder().name(getName()).priceList(new ArrayList<>()).build();
        BeanUtils.copyProperties(this, serviceResponse, "priceList");

        getPriceList().forEach(servicePrice -> serviceResponse.getPriceList().add(servicePrice.toResponse()));
        return serviceResponse;
    }
}
