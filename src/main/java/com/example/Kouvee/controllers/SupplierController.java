package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.supplier.SupplierRequest;
import com.example.Kouvee.models.supplier.SupplierResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.SupplierServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.SUPPLIER)
public class SupplierController implements BaseController<SupplierRequest, SupplierResponse> {

    @Autowired
    SupplierServiceImpl supplierService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<SupplierResponse> find(@PathVariable Long id,@Owner User user) {

        return ResponseHelper.ok(supplierService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<SupplierResponse> delete(@PathVariable Long id, @Owner User user) {

        return ResponseHelper.ok(supplierService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<SupplierResponse> store(@RequestBody SupplierRequest obj, @Owner User user) {
        return ResponseHelper.ok(supplierService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<SupplierResponse> update(@PathVariable Long id, @RequestBody SupplierRequest obj,@Owner User user) {
        return ResponseHelper.ok(supplierService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<SupplierResponse>> searchByKeyword(@PathVariable String keyword, @Owner User user) {
        List<SupplierResponse> responses = new ArrayList<>();
        supplierService.searchByKeyword(keyword).forEach(supplier -> responses.add(supplier.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping
    public Response<List<SupplierResponse>> all(@Owner User user) {
        List<SupplierResponse> responses = new ArrayList<>();
        supplierService.all().forEach(supplier -> responses.add(supplier.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    public Response<List<SupplierResponse>> all(String sortBy, String orderBy, int offset, int limit,
                                                @RequestParam(required = false) String keyword, User user) {
        return null;
    }
}
