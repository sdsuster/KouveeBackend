package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.models.service_transaction.ServiceTransactionRequest;
import com.example.Kouvee.models.service_transaction.ServiceTransactionResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.ServiceTransactionServiceImpl;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import com.example.Kouvee.utils.PageableHelper;
import com.example.Kouvee.utils.PagingHelper;
import io.swagger.annotations.Api;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.example.Kouvee.constants.APIConstant.ADMIN;

@Api
@RestController
@RequestMapping(APIConstant.TRANSACTION_SERVICE)
public class ServiceTransactionController implements BaseController<ServiceTransactionRequest, ServiceTransactionResponse> {


    @Autowired
    ServiceTransactionServiceImpl serviceTransactionService;
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ServiceTransactionResponse> find(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(serviceTransactionService.find(id).toResponse());
    }
    @PostMapping(APIConstant.PAYMENT)
    Response<ServiceTransactionResponse> payment(@PathVariable long id, @RequestParam long totalPayment, @RequestParam long discount, @Customer User user){
        return ResponseHelper.ok(serviceTransactionService.pay(id, totalPayment, discount, user).toResponse());
    }
    @GetMapping(APIConstant.BASE_USER)
    @SneakyThrows
    public Response<List<ServiceTransactionResponse>> findByUser(@RequestParam(value = "start", required = false) String  start, @RequestParam(value = "end", required = false) String end, @Customer User user) {

        List<ServiceTransactionResponse> responseList = new ArrayList<>();
        if(start != null && end != null){
            serviceTransactionService.allByUserId(simpleDateFormat.parse(start), simpleDateFormat.parse(end), user.getId()).stream().forEach(serviceTransaction -> responseList.add(serviceTransaction.toResponse()));

        }else{

            serviceTransactionService.allByUserId(user.getId()).stream().forEach(serviceTransaction -> responseList.add(serviceTransaction.toResponse()));
       }
        return ResponseHelper.ok(responseList);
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
        return all("no", "desc", 1, 99999, keyword, user);
    }

    @Override
    @GetMapping
    public Response<List<ServiceTransactionResponse>> all(User user) {
        return all("no", "desc", 1, 99999, null, user);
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
