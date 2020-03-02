package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.product.ProductRequest;
import com.example.Kouvee.models.product.ProductResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ProductServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.PRODUCT)
public class ProductController implements BaseController<ProductRequest, ProductResponse> {

    @Autowired
    ProductServiceImpl productService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ProductResponse> find(@PathVariable Long id,@Owner User user) {

        return ResponseHelper.ok(productService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ProductResponse> delete(@PathVariable Long id, @Owner User user) {

        return ResponseHelper.ok(productService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<ProductResponse> store(@RequestBody ProductRequest obj, @Owner User user) {
        return ResponseHelper.ok(productService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ProductResponse> update(@PathVariable Long id, @RequestBody ProductRequest obj,@Owner User user) {
        return ResponseHelper.ok(productService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<ProductResponse>> searchByKeyword(@PathVariable String keyword, @Owner User user) {
        List<ProductResponse> productResponses = new ArrayList<>();
        productService.searchByKeyword(keyword).forEach(product -> productResponses.add(product.toResponse()));
        return ResponseHelper.ok(productResponses);
    }

    @Override
    @GetMapping
    public Response<List<ProductResponse>> all(@Owner User user) {
        List<ProductResponse> productResponses = new ArrayList<>();
        productService.all().forEach(product -> productResponses.add(product.toResponse()));
        return ResponseHelper.ok(productResponses);
    }

    @Override
    public Response<List<ProductResponse>> all(String sortBy, String orderBy, int offset, int limit,
                                               @RequestParam(required = false) String keyword, User user) {
        return null;
    }
}
