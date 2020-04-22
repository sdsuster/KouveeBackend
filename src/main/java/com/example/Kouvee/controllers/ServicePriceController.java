package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeResponse;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animal_type.AnimalTypeResponse;
import com.example.Kouvee.models.service.Service;
import com.example.Kouvee.models.service.ServiceResponse;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_price.ServicePriceRequest;
import com.example.Kouvee.models.service_price.ServicePriceResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ServicePriceServiceImpl;
import com.example.Kouvee.utils.PageableHelper;
import com.example.Kouvee.utils.PagingHelper;
import io.swagger.annotations.Api;
import org.hibernate.LockOptions;
import org.hibernate.cfg.NotYetImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Api
@RestController
@RequestMapping(APIConstant.SERVICE_PRICE)
public class ServicePriceController implements BaseController<ServicePriceRequest, ServicePriceResponse> {

    @Autowired
    ServicePriceServiceImpl servicePriceService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ServicePriceResponse> find(@PathVariable Long id,@Customer User user) {

        return ResponseHelper.ok(servicePriceService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ServicePriceResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(servicePriceService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<ServicePriceResponse> store(@RequestBody ServicePriceRequest obj, @Customer User user) {
        return ResponseHelper.ok(servicePriceService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ServicePriceResponse> update(@PathVariable Long id, @RequestBody ServicePriceRequest obj,@Customer User user) {
        return ResponseHelper.ok(servicePriceService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<ServicePriceResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        return  all(null, null, 1, 999999999, keyword, user);
    }

    @Override
    @GetMapping
    public Response<List<ServicePriceResponse>> all(@Customer User user) {
        return  all(null, null, 1, 999999999, null, user);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<ServicePriceResponse>> all(@RequestParam(required = false) String sortBy,
                                               @RequestParam(required = false) String orderBy,
                                               @RequestParam(defaultValue = "1") int offset,
                                               @RequestParam(defaultValue = "25") int limit,
                                               @RequestParam(required = false) String keyword,
                                               @Customer User user) {
        Page<ServicePrice> page = servicePriceService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<ServicePriceResponse> responseList = new ArrayList<>();
        page.stream().distinct()
                                .filter(servicePrice -> servicePrice.getType().getDeletedAt() == null &&
                                                        servicePrice.getService().getDeletedAt() == null &&
                                                        servicePrice.getSize().getDeletedAt() == null)
                                .filter(servicePrice -> keyword == null || (servicePrice.getType().getName().toLowerCase().contains(keyword) ||
                                                        servicePrice.getService().getName().toLowerCase().contains(keyword)||
                                                        servicePrice.getSize().getName().toLowerCase().contains(keyword)))
                                .forEach(o -> responseList.add(o.toResponse()));

        Response<List<ServicePriceResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @GetMapping(APIConstant.SERVICE_PRICE_ANIMAL_PAGE)
    public Response<List<ServicePriceResponse>> all(@PathVariable Long id,
                                                    @RequestParam(required = false) String sortBy,
                                                    @RequestParam(required = false) String orderBy,
                                                    @RequestParam(defaultValue = "1") int offset,
                                                    @RequestParam(defaultValue = "25") int limit,
                                                    @RequestParam(required = false) String keyword,
                                                    @Customer User user) {
        Page<ServicePrice> page = servicePriceService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), id, keyword);
//        List<ServicePriceResponse> responseList = new ArrayList<>();
//        page.stream().distinct()
//                .filter(servicePrice -> servicePrice.getType().getDeletedAt() == null &&
//                        servicePrice.getService().getDeletedAt() == null &&
//                        servicePrice.getSize().getDeletedAt() == null)
//                .filter(servicePrice -> keyword == null || (servicePrice.getType().getName().toLowerCase().contains(keyword) ||
//                        servicePrice.getService().getName().toLowerCase().contains(keyword)||
//                        servicePrice.getSize().getName().toLowerCase().contains(keyword)))
//                .forEach(o -> responseList.add(o.toResponse()));

        Response<List<ServicePriceResponse>> response = ResponseHelper.ok(page.get()
                    .flatMap(servicePrice -> Stream.of(servicePrice.toResponse()))
                    .collect(Collectors.toList()));
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @GetMapping(APIConstant.SERVICE_PRICE_ANIMAL)
    public Response<List<ServicePriceResponse>> all(@PathVariable Long id,
                                                    @RequestParam(required = false) String keyword,
                                                    @Customer User user) {
        Page<ServicePrice> page = servicePriceService.pagination(PageableHelper.of(null, null, 1, 999999), id, keyword);

        Response<List<ServicePriceResponse>> response = ResponseHelper.ok(page.get()
                .flatMap(servicePrice -> Stream.of(servicePrice.toResponse()))
                .collect(Collectors.toList()));
        response.setPaging(PagingHelper.of(999999, page));

        return response;
    }
    @PatchMapping
    public Response<List<ServicePriceResponse>> delete(@RequestBody List<Long> ids, @Customer User user){
        return  ResponseHelper
                .ok(servicePriceService.delete(ids)
                        .flatMap(servicePrice -> Stream.of(servicePrice.toResponse()))
                        .collect(Collectors.toList())
                );
    }
    @GetMapping(APIConstant.AVAILABLE_SERVICE_PRICE__ANIMAL_TYPE)
    public Response<List<AnimalTypeResponse>> getAvailableAnimalType(@PathVariable Long id){
        return ResponseHelper
                .ok(servicePriceService.getAvailableAnimalType(id)
                        .map(AnimalType::toResponse).collect(Collectors.toList()));
    }
    @GetMapping(APIConstant.AVAILABLE_SERVICE_PRICE__ANIMAL_SIZE)
    public Response<List<AnimalSizeResponse>> getAvailableAnimalSize(@PathVariable Long id, @PathVariable Long id_type){
        return ResponseHelper
                .ok(servicePriceService.getAvailableAnimalSize(id, id_type)
                        .map(AnimalSize::toResponse).collect(Collectors.toList()));
    }
}
