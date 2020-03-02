package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_price.ServicePriceRequest;
import com.example.Kouvee.repositories.ServicePriceRepository;
import com.example.Kouvee.services.ServicePriceService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.hibernate.cfg.NotYetImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ServicePriceServiceImpl implements ServicePriceService {
    @Autowired
    ServicePriceRepository servicePriceRepository;

    @Autowired
    AnimalTypeServiceImpl animalTypeService;

    @Autowired
    AnimalSizeServiceImpl animalSizeService;

    @Autowired
    ServiceServiceImpl serviceService;

    public static final String NOT_FOUND_MSG = "Harga layanan tidak ditemukan!";

    @Override
    @SneakyThrows
    public ServicePrice find(Long id) {
        return Optional.ofNullable(servicePriceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
    }

    @Override
    @SneakyThrows
    public ServicePrice delete(Long id) {
        ServicePrice servicePrice = Optional.ofNullable(servicePriceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
        servicePrice.setDeletedAt(new Date());
        return servicePriceRepository.save(servicePrice);
    }

    @Override
    public ServicePrice store(ServicePriceRequest obj) {
        ServicePrice servicePrice = ServicePrice.builder()
                .price(obj.getPrice())
                .size(animalSizeService.find(obj.getSize()))
                .type(animalTypeService.find(obj.getType()))
                .service(serviceService.find(obj.getService()))
                .build();
        return servicePriceRepository.save(servicePrice);
    }

    @Override
    @SneakyThrows
    public ServicePrice update(Long id, ServicePriceRequest obj) {
        ServicePrice servicePrice = Optional.ofNullable(servicePriceRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));

        servicePrice.setPrice(obj.getPrice());
        if(obj.getService() != null){
            servicePrice.setService(serviceService.find(obj.getService()));
        }
        if(obj.getSize() != null){
            servicePrice.setSize(animalSizeService.find(obj.getSize()));
        }
        if(obj.getType() != null){
            servicePrice.setType(animalTypeService.find(obj.getType()));
        }

        return servicePriceRepository.save(servicePrice);
    }

    @Override
    public List<ServicePrice> all() {
        throw new NotYetImplementedException();
        //return productRepository.findByDeletedAtIsNull();
    }

    @Override
    public List<ServicePrice> searchByKeyword(String keyword) {
        throw new NotYetImplementedException();
    }

    @Override
    public Page<ServicePrice> pagination(Pageable pageable, String keyword) {
        return servicePriceRepository.findByDeletedAtIsNull(pageable);
    }
}
