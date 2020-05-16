package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product.ProductRequest;
import com.example.Kouvee.models.product.ProductResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ProductServiceImpl;
import com.example.Kouvee.utils.PageableHelper;
import com.example.Kouvee.utils.PagingHelper;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Api
@RestController
@RequestMapping(APIConstant.PRODUCT)
public class ProductController implements BaseController<ProductRequest, ProductResponse> {

    @Autowired
    ProductServiceImpl productService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ProductResponse> find(@PathVariable Long id,@Customer User user) {

        return ResponseHelper.ok(productService.find(id).toResponse());
    }

    @GetMapping("top")
    public Response<List<ProductResponse>> top() {

        List<ProductResponse> productResponses = new ArrayList<>();
        productService.top().forEach(product -> productResponses.add(product.toResponse()));
        return ResponseHelper.ok(productResponses);
    }
    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ProductResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(productService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<ProductResponse> store(@RequestBody ProductRequest obj, @Customer User user) {
        return ResponseHelper.ok(productService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ProductResponse> update(@PathVariable Long id, @RequestBody ProductRequest obj,@Customer User user) {
        return ResponseHelper.ok(productService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<ProductResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<ProductResponse> productResponses = new ArrayList<>();
        productService.searchByKeyword(keyword).forEach(product -> productResponses.add(product.toResponse()));
        return ResponseHelper.ok(productResponses);
    }

    @GetMapping(APIConstant.MINIMUM)
    public Response<List<ProductResponse>> allMinimum(@Customer User user) {
        return allMinimum(null, null, 1, 9999, "", user);
    }

    @GetMapping(APIConstant.MINIMUM+APIConstant.BASE_SEARCH)
    public Response<List<ProductResponse>> searchByKeywordMinimum(@PathVariable String keyword, @Customer User user) {
        return allMinimum(null, null, 1, 9999, keyword, user);
    }

    @Override
    @GetMapping
    public Response<List<ProductResponse>> all(@Customer User user) {
        List<ProductResponse> productResponses = new ArrayList<>();
        productService.all().forEach(product -> productResponses.add(product.toResponse()));
        return ResponseHelper.ok(productResponses);
    }
    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<ProductResponse>> all(@RequestParam(required = false) String sortBy,
                                               @RequestParam(required = false) String orderBy,
                                               @RequestParam(defaultValue = "1") int offset,
                                               @RequestParam(defaultValue = "25") int limit,
                                               @RequestParam(required = false) String keyword,
                                               @Customer User user) {
        Page<Product> page = productService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        return getListResponse(limit, page, keyword);
    }
    @GetMapping(APIConstant.MINIMUM+APIConstant.PAGINATION)
    public Response<List<ProductResponse>> allMinimum(@RequestParam(required = false) String sortBy,
                                               @RequestParam(required = false) String orderBy,
                                               @RequestParam(defaultValue = "1") int offset,
                                               @RequestParam(defaultValue = "25") int limit,
                                               @RequestParam(required = false) String keyword,
                                               @Customer User user) {
        Page<Product> page = productService.paginationBelowMinimum(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        return getListResponse(limit, page, keyword);
    }
    @GetMapping(APIConstant.PRODUCT_SUPPLIER)
    public Response<List<ProductResponse>> allBySupplier(
                                                  @RequestParam(required = true) Long supplier,
                                                  @Customer User user) {
        List<ProductResponse> responseList = new ArrayList<>();
        productService.pagination(supplier).forEach(o -> responseList.add(o.toResponse()));
        return ResponseHelper.ok(responseList);
    }

    private Response<List<ProductResponse>> getListResponse(@RequestParam(defaultValue = "25") int limit, Page<Product> page, String keyword) {
        List<ProductResponse> responseList = new ArrayList<>();
        page.filter(product -> product.getDeletedAt() == null && (keyword==null || product.getName().toLowerCase().contains(keyword.toLowerCase()))).forEach(o -> responseList.add(o.toResponse()));

        Response<List<ProductResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }

    @PatchMapping
    public Response<List<ProductResponse>> delete(@RequestBody List<Long> ids, @Customer User user){
        return  ResponseHelper
                .ok(productService.delete(ids)
                        .flatMap(product -> Stream.of(product.toResponse()))
                        .collect(Collectors.toList())
                );
    }
}
