package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.service.ServiceRequest;
import com.example.Kouvee.models.service.ServiceResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ServiceServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.SERVICE)
public class ServiceController implements BaseController<ServiceRequest, ServiceResponse> {

    @Autowired
    ServiceServiceImpl serviceService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ServiceResponse> find(@PathVariable Long id,@Owner User user) {

        return ResponseHelper.ok(serviceService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ServiceResponse> delete(@PathVariable Long id, @Owner User user) {

        return ResponseHelper.ok(serviceService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<ServiceResponse> store(@RequestBody ServiceRequest obj, @Owner User user) {
        return ResponseHelper.ok(serviceService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ServiceResponse> update(@PathVariable Long id, @RequestBody ServiceRequest obj,@Owner User user) {
        return ResponseHelper.ok(serviceService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<ServiceResponse>> searchByKeyword(@PathVariable String keyword, @Owner User user) {
        List<ServiceResponse> serviceResponses = new ArrayList<>();
        serviceService.searchByKeyword(keyword).forEach(product -> serviceResponses.add(product.toResponse()));
        return ResponseHelper.ok(serviceResponses);
    }

    @Override
    @GetMapping
    public Response<List<ServiceResponse>> all(@Owner User user) {
        List<ServiceResponse> serviceResponses = new ArrayList<>();
        serviceService.all().forEach(product -> serviceResponses.add(product.toResponse()));
        return ResponseHelper.ok(serviceResponses);
    }

    @Override
    public Response<List<ServiceResponse>> all(String sortBy, String orderBy, int offset, int limit,
                                               @RequestParam(required = false) String keyword, User user) {
        return null;
    }
}
