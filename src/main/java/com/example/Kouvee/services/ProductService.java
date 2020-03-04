package com.example.Kouvee.services;

import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product.ProductRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Stream;

public interface ProductService extends BaseService<ProductRequest, Product> {
    Stream<Product> delete(List<Long> ids);
    Product uploadImage(MultipartFile file, Long id)throws Exception;
}
