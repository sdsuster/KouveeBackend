package com.example.Kouvee.services;

import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.models.supplier.SupplierRequest;

import java.util.List;
import java.util.stream.Stream;

public interface SupplierService extends BaseService<SupplierRequest, Supplier> {
    Stream<Supplier> delete(List<Long> ids);
}
