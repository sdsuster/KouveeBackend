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
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    ProductRepository productRepository;

    @Autowired
    SupplierServiceImpl supplierService;

    @Autowired
    FileServiceImpl fileService;

    @Autowired
    ProcurementServiceImpl procurementService;


    @Override
    @SneakyThrows
    public Product find(Long id) {
        return Optional.ofNullable(productRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException("Tipe hewan tidak ditemukan!"));
    }
    @SneakyThrows
    public List<Product> top() {
        return productRepository.findTop6ByDeletedAtIsNullOrderByTotalSoldDesc();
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

            throw new NotFoundException("Produk tidak ditemukan!");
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

        ExampleMatcher nameMatcher = getMatcher();

        Example<Product> productExample = getExample(keyword, nameMatcher);



        if(keyword != null){
            productRepository.findAll(productExample).stream().filter(product -> product.getDeletedAt() == null && product.getName().toLowerCase().contains(keyword)).
                    forEach(products::add);
        }else {
            productRepository.findAll().stream().filter(product -> product.getDeletedAt() == null ).
                    forEach(products::add);
        }
        return products;
    }

    private Example<Product> getExample(String keyword, ExampleMatcher nameMatcher) {
        return Example.of(Product.builder().name(keyword).build(), nameMatcher);
    }

    private ExampleMatcher getMatcher() {
        return ExampleMatcher.matchingAny()
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
    }


    @Override
    public Page<Product> pagination(Pageable pageable, String keyword) {
        if(keyword ==null)
            return productRepository.findByDeletedAtIsNull(pageable);
        else {
            ExampleMatcher nameMatcher = getMatcher();
            Example<Product> animalSizeExample = getExample(keyword, nameMatcher);

            return productRepository.findAll(animalSizeExample, pageable);
        }
    }

    public Page<Product> paginationBelowMinimum(Pageable pageable, String keyword) {
        if(keyword ==null)
            return productRepository.findAllBelowMinimum("", pageable);
        else {

            return productRepository.findAllBelowMinimum(keyword, pageable);
        }
    }
    @Transactional
    public List<Product> pagination( Long idsupplier) {
        return productRepository.findBySupplierIdAndDeletedAtIsNullOrderByName(idsupplier);
    }

    @Override
    public Stream<Product> delete(List<Long> ids) {

        return productRepository.findByIdInAndDeletedAtIsNull(ids).stream().flatMap(product -> {
            product.setDeletedAt( new Date());
            productRepository.save(product);
            return Stream.of(product);
        });
    }

    @Override
    public Product uploadImage(MultipartFile file, Long id) throws Exception{
        Product product = productRepository.findByIdAndDeletedAtIsNull(id);
        String path = fileService.uploadImage(file, FileServiceImpl.PRODUCT_PICS_FILE_DIR, product.getId().toString());
        product.setPhotoUrl(path+"?ts="+new Date().getTime());
        return productRepository.save(product);
    }
}
