package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.service.Service;
import com.example.Kouvee.models.service.ServiceRequest;
import com.example.Kouvee.models.service.ServiceResponse;
import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.models.supplier.SupplierResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ServiceServiceImpl;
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
@RequestMapping(APIConstant.SERVICE)
public class ServiceController implements BaseController<ServiceRequest, ServiceResponse> {

    @Autowired
    ServiceServiceImpl serviceService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ServiceResponse> find(@PathVariable Long id,@Customer User user) {

        return ResponseHelper.ok(serviceService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ServiceResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(serviceService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<ServiceResponse> store(@RequestBody ServiceRequest obj, @Customer User user) {
        return ResponseHelper.ok(serviceService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ServiceResponse> update(@PathVariable Long id, @RequestBody ServiceRequest obj,@Customer User user) {
        return ResponseHelper.ok(serviceService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<ServiceResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<ServiceResponse> serviceResponses = new ArrayList<>();
        serviceService.searchByKeyword(keyword).forEach(product -> serviceResponses.add(product.toResponse()));
        return ResponseHelper.ok(serviceResponses);
    }

    @Override
    @GetMapping
    public Response<List<ServiceResponse>> all(@Customer User user) {
        List<ServiceResponse> serviceResponses = new ArrayList<>();
        serviceService.all().forEach(product -> serviceResponses.add(product.toResponse()));
        return ResponseHelper.ok(serviceResponses);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<ServiceResponse>> all(@RequestParam(required = false) String sortBy,
                                                @RequestParam(required = false) String orderBy,
                                                @RequestParam(defaultValue = "1") int offset,
                                                @RequestParam(defaultValue = "25") int limit,
                                                @RequestParam(required = false) String keyword,
                                                @Customer User user) {
        Page<Service> page = serviceService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<ServiceResponse> responseList = new ArrayList<>();
        page.stream().distinct().filter(service -> service.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<ServiceResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @PatchMapping
    public Response<List<ServiceResponse>> delete(@RequestBody List<Long> ids, @Customer User user){
        return  ResponseHelper
                .ok(serviceService.delete(ids)
                        .flatMap(service -> Stream.of(service.toResponse()))
                        .collect(Collectors.toList())
                );
    }
}
