package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animal_type.AnimalTypeResponse;
import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.models.supplier.SupplierRequest;
import com.example.Kouvee.models.supplier.SupplierResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.SupplierServiceImpl;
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
@RequestMapping(APIConstant.SUPPLIER)
public class SupplierController implements BaseController<SupplierRequest, SupplierResponse> {

    @Autowired
    SupplierServiceImpl supplierService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<SupplierResponse> find(@PathVariable Long id,@Customer User user) {

        return ResponseHelper.ok(supplierService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<SupplierResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(supplierService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<SupplierResponse> store(@RequestBody SupplierRequest obj, @Customer User user) {
        return ResponseHelper.ok(supplierService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<SupplierResponse> update(@PathVariable Long id, @RequestBody SupplierRequest obj,@Customer User user) {
        return ResponseHelper.ok(supplierService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<SupplierResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<SupplierResponse> responses = new ArrayList<>();
        supplierService.searchByKeyword(keyword).forEach(supplier -> responses.add(supplier.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping
    public Response<List<SupplierResponse>> all(@Customer User user) {
        List<SupplierResponse> responses = new ArrayList<>();
        supplierService.all().forEach(supplier -> responses.add(supplier.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<SupplierResponse>> all(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {
        Page<Supplier> page = supplierService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<SupplierResponse> responseList = new ArrayList<>();
        page.filter(supplier -> supplier.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<SupplierResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @PatchMapping
    public Response<List<SupplierResponse>> delete(@RequestBody List<Long> ids, @Customer User user){
        return  ResponseHelper
                .ok(supplierService.delete(ids)
                        .flatMap(supplier -> Stream.of(supplier.toResponse()))
                        .collect(Collectors.toList())
                );
    }
}
