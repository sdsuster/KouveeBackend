package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransactionRequest;
import com.example.Kouvee.models.product_transaction.ProductTransactionResponse;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransactionRequest;
import com.example.Kouvee.models.service_transaction.ServiceTransactionResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ServiceTransactionServiceImpl;
import com.example.Kouvee.utils.PageableHelper;
import com.example.Kouvee.utils.PagingHelper;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.TRANSACTION_SERVICE)
public class ServiceTransactionController implements BaseController<ServiceTransactionRequest, ServiceTransactionResponse> {


    @Autowired
    ServiceTransactionServiceImpl serviceTransactionService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ServiceTransactionResponse> find(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(serviceTransactionService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ServiceTransactionResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(serviceTransactionService.delete(id).toResponse());
    }

    @Override
//    @PostMapping
    public Response<ServiceTransactionResponse> store(@RequestBody ServiceTransactionRequest obj, @Customer User user) {
        return ResponseHelper.ok(serviceTransactionService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ServiceTransactionResponse> update(@PathVariable Long id, @RequestBody ServiceTransactionRequest obj,@Customer User user) {
        return ResponseHelper.ok(serviceTransactionService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<ServiceTransactionResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<ServiceTransactionResponse> responses = new ArrayList<>();
        serviceTransactionService.searchByKeyword(keyword).forEach(e -> responses.add(e.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping
    public Response<List<ServiceTransactionResponse>> all(@Customer User user) {
        List<ServiceTransactionResponse> responses = new ArrayList<>();
        serviceTransactionService.all().stream().filter(animalSize -> animalSize.getDeletedAt() ==null).forEach(e -> responses.add(e.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<ServiceTransactionResponse>> all(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {

        Page<ServiceTransaction> page = serviceTransactionService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<ServiceTransactionResponse> responseList = new ArrayList<>();
        page.filter(serviceTransaction -> serviceTransaction.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<ServiceTransactionResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }

}
