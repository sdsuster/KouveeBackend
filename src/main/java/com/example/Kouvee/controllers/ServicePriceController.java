package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.service.ServiceResponse;
import com.example.Kouvee.models.service_price.ServicePriceRequest;
import com.example.Kouvee.models.service_price.ServicePriceResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ServicePriceServiceImpl;
import io.swagger.annotations.Api;
import org.hibernate.cfg.NotYetImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.SERVICE_PRICE)
public class ServicePriceController implements BaseController<ServicePriceRequest, ServicePriceResponse> {

    @Autowired
    ServicePriceServiceImpl servicePriceService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ServicePriceResponse> find(@PathVariable Long id,@Owner User user) {

        return ResponseHelper.ok(servicePriceService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ServicePriceResponse> delete(@PathVariable Long id, @Owner User user) {

        return ResponseHelper.ok(servicePriceService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<ServicePriceResponse> store(@RequestBody ServicePriceRequest obj, @Owner User user) {
        return ResponseHelper.ok(servicePriceService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ServicePriceResponse> update(@PathVariable Long id, @RequestBody ServicePriceRequest obj,@Owner User user) {
        return ResponseHelper.ok(servicePriceService.update(id, obj).toResponse());
    }


    @Override
    public Response<List<ServicePriceResponse>> searchByKeyword(String keyword, User user) {
        throw new NotYetImplementedException();
    }

    @Override
    public Response<List<ServicePriceResponse>> all(User user) {
        throw new NotYetImplementedException();
    }

    @Override
    public Response<List<ServicePriceResponse>> all(String sortBy, String orderBy, int offset, int limit,
                                                    @RequestParam(required = false) String keyword, User user) {
        return null;
    }
}
