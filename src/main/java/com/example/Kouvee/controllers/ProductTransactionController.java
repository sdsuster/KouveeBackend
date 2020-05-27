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
import com.example.Kouvee.repositories.ProductTransactionRepository;
import com.example.Kouvee.services.Impl.PdfServiceImpl;
import com.example.Kouvee.services.Impl.ProductTransactionServiceImpl;
import com.example.Kouvee.utils.DateFormatter;
import com.example.Kouvee.utils.PageableHelper;
import com.example.Kouvee.utils.PagingHelper;
import io.swagger.annotations.Api;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Api
@RestController
@RequestMapping(APIConstant.TRANSACTION_PRODUCT)
public class ProductTransactionController implements BaseController<ProductTransactionRequest, ProductTransactionResponse> {


    @Autowired
    ProductTransactionServiceImpl transactionService;

    @Autowired
    ProductTransactionRepository repository;

    @Autowired
    PdfServiceImpl pdfService;

    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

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

    @PutMapping(APIConstant.DETAIL)
    public Response<ProductTransactionResponse> updateDetail(@PathVariable Long id, @RequestParam Long to,@Customer User user) {
        return ResponseHelper.ok(transactionService.updateDetail(id, to).toResponse());
    }

    @DeleteMapping(APIConstant.DETAIL)
    public Response<ProductTransactionResponse> updateDetail(@PathVariable Long id, @Customer User user) {
        return ResponseHelper.ok(transactionService.deleteDetail(id).toResponse());
    }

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

    @GetMapping("history")
    @SneakyThrows
    public Response<List<ProductTransactionResponse>> all(@RequestParam(required = false) String start,
                                                          @RequestParam(required = false) String end,
                                                          @Customer User user) {

        List<ProductTransactionResponse> responseList = new ArrayList<>();
        if(start == null || end == null){

            repository.findAllByMember_IdAndDeletedAtIsNull(user.getId())
                    .stream().forEach(serviceTransaction -> responseList.add(serviceTransaction.toResponse()));
        }else{
            repository.findAllByMember_IdAndCreatedGreaterThanEqualAndCreatedLessThanEqualAndDeletedAtIsNull(user.getId(), simpleDateFormat.parse(start), simpleDateFormat.parse(end))
                    .stream().forEach(serviceTransaction -> responseList.add(serviceTransaction.toResponse()));
        }
        return ResponseHelper.ok(responseList);
    }

    @GetMapping("nota/{id}")
    @SneakyThrows
    public byte[] nota(@PathVariable long id, HttpServletResponse response) {

        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-nota-produk-"+id+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-nota-produk-"+id+".pdf\"");
        return pdfService.notaProduk(id).toByteArray();
    }
}
