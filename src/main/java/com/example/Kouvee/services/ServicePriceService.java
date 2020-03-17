package com.example.Kouvee.services;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.service.Service;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_price.ServicePriceRequest;
import com.example.Kouvee.models.service_price.ServicePriceResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Stream;

public interface ServicePriceService extends BaseService<ServicePriceRequest, ServicePrice> {
    Stream<ServicePrice> delete(List<Long> ids);
    Page<ServicePrice> pagination(Pageable pageable, Long animalId, String keyword);
}
