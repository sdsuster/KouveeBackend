package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal_size.AnimalSizeResponse;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.product_transaction.ProductTransactionRequest;
import com.example.Kouvee.models.product_transaction.ProductTransactionResponse;
import com.example.Kouvee.models.service_transaction.ServiceTransactionResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.ProductTransactionServiceImpl;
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
@RequestMapping(APIConstant.TRANSACTION_PRODUCT)
public class ProductTransactionController implements BaseController<ProductTransactionRequest, ProductTransactionResponse> {


    @Autowired
    ProductTransactionServiceImpl transactionService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<ProductTransactionResponse> find(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(transactionService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<ProductTransactionResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(transactionService.delete(id).toResponse());
    }

    @Override
//    @PostMapping
    public Response<ProductTransactionResponse> store(@RequestBody ProductTransactionRequest obj, @Customer User user) {
        return ResponseHelper.ok(transactionService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<ProductTransactionResponse> update(@PathVariable Long id, @RequestBody ProductTransactionRequest obj,@Customer User user) {
        return ResponseHelper.ok(transactionService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<ProductTransactionResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<ProductTransactionResponse> responses = new ArrayList<>();
        transactionService.searchByKeyword(keyword).forEach(animalSize -> responses.add(animalSize.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping
    public Response<List<ProductTransactionResponse>> all(@Customer User user) {
        List<ProductTransactionResponse> responses = new ArrayList<>();
        transactionService.all().stream().filter(animalSize -> animalSize.getDeletedAt() ==null).forEach(animalSize -> responses.add(animalSize.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<ProductTransactionResponse>> all(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {

        Page<ProductTransaction> page = transactionService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<ProductTransactionResponse> responseList = new ArrayList<>();
        page.filter(animalSize -> animalSize.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<ProductTransactionResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }

    @PostMapping(APIConstant.PAYMENT)
    Response<ProductTransactionResponse> payment(@PathVariable long id, @RequestParam long totalPayment, @RequestParam long discount, @Customer User user){
        return ResponseHelper.ok(transactionService.pay(id, totalPayment, discount, user).toResponse());
    }
}
