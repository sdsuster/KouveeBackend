package com.example.Kouvee.models.service_price;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeResponse;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animal_type.AnimalTypeResponse;
import com.example.Kouvee.models.base.BaseResponse;
import com.example.Kouvee.models.service.Service;
import com.example.Kouvee.models.service.ServiceResponse;
import lombok.*;

import javax.persistence.*;

@EqualsAndHashCode(callSuper = true)
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServicePriceResponse  extends BaseResponse {
    private double price;

    private ServiceResponse service;

    private AnimalSizeResponse size;

    private AnimalTypeResponse type;
}
