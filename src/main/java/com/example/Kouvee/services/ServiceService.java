package com.example.Kouvee.services;

import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.service.Service;
import com.example.Kouvee.models.service.ServiceRequest;

import java.util.List;
import java.util.stream.Stream;

public interface ServiceService extends BaseService<ServiceRequest, Service> {
    Stream<Service> delete(List<Long> ids);
}
