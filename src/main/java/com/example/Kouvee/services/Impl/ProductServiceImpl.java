package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product.ProductRequest;
import com.example.Kouvee.repositories.ProductRepository;
import com.example.Kouvee.services.ProductService;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    ProductRepository productRepository;

    @Autowired
    SupplierServiceImpl supplierService;


    @Override
    @SneakyThrows
    public Product find(Long id) {
        return Optional.ofNullable(productRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("Tipe hewan tidak ditemukan!"));
    }

    @Override
    @SneakyThrows
    public Product delete(Long id) {
        Product product = Optional.ofNullable(productRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(product == null){

            throw new NotFoundException("Tipe hewan tidak ditemukan!");
        }else {
            product.setDeletedAt(new Date());
        }
        return productRepository.save(product);
    }

    @Override
    public Product store(ProductRequest obj) {
        Product product = Product.builder()
                .minimum(obj.getMinimum())
                .price(obj.getPrice())
                .stock(0)
                .supplier(supplierService.find(obj.getSupplier()))
                .totalSold(0)
                .unit(obj.getUnit())
                .name(obj.getName())
                .build();
        return productRepository.save(product);
    }

    @Override
    @SneakyThrows
    public Product update(Long id, ProductRequest obj) {
        Product product = Optional.ofNullable(productRepository.findByIdAndDeletedAtIsNull(id)).orElse(null);
        if(product == null){

            throw new NotFoundException("Tipe hewan tidak ditemukan!");
        }else {
            product.setName(obj.getName());
            product.setMinimum(obj.getMinimum());
            product.setPrice(obj.getPrice());
            if(obj.getSupplier() != null){
                product.setSupplier(supplierService.find(obj.getSupplier()));
            }
            product.setUnit(obj.getUnit());
        }
        return productRepository.save(product);
    }

    @Override
    public List<Product> all() {
        return productRepository.findByDeletedAtIsNull();
    }

    @Override
    public List<Product> searchByKeyword(String keyword) {
        List<Product> products = new ArrayList<>();

        ExampleMatcher nameMatcher = ExampleMatcher.matchingAny()
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());

        Example<Product> productExample = Example.of(Product.builder().name(keyword).build(), nameMatcher);

        productRepository.findAll(productExample).stream().filter(supplier -> supplier.getDeletedAt() == null).
                forEach(products::add);

        return products;
    }

    @Override
    public Page<Product> pagination(Pageable pageable, String keyword) {
        return productRepository.findByDeletedAtIsNull(pageable);
    }
}
