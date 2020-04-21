package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal.AnimalRequest;
import com.example.Kouvee.models.animal.AnimalResponse;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeResponse;
import com.example.Kouvee.models.supplier.SupplierRequest;
import com.example.Kouvee.models.supplier.SupplierResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.AnimalServiceImpl;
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
@RequestMapping(APIConstant.ANIMAL)
public class AnimalController implements BaseController<AnimalRequest, AnimalResponse> {

    @Autowired
    AnimalServiceImpl animalService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<AnimalResponse> find(@PathVariable Long id,@Customer User user) {

        return ResponseHelper.ok(animalService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<AnimalResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(animalService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<AnimalResponse> store(@RequestBody AnimalRequest obj, @Customer User user) {
        return ResponseHelper.ok(animalService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<AnimalResponse> update(@PathVariable Long id, @RequestBody AnimalRequest obj,@Customer User user) {
        return ResponseHelper.ok(animalService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<AnimalResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<AnimalResponse> responses = new ArrayList<>();
        animalService.searchByKeyword(keyword).forEach(animalResponse -> responses.add(animalResponse.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping
    public Response<List<AnimalResponse>> all(@Customer User user) {
        List<AnimalResponse> responses = new ArrayList<>();
        animalService.all().stream().filter(animal -> animal.getDeletedAt() == null).forEach(animalResponse -> responses.add(animalResponse.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<AnimalResponse>> all(@RequestParam(required = false) String sortBy,
                                      @RequestParam(required = false) String orderBy,
                                      @RequestParam(defaultValue = "1") int offset,
                                      @RequestParam(defaultValue = "25") int limit,
                                      @RequestParam(required = false) String keyword,
                                      @Customer User user) {

        Page<Animal> page = animalService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<AnimalResponse> responseList = new ArrayList<>();
        page.filter(animal -> animal.getDeletedAt() == null ).forEach(o -> responseList.add(o.toResponse()));

        Response<List<AnimalResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @PatchMapping
    public Response<List<AnimalResponse>> delete(@RequestBody List<Long> ids, @Customer User user){
        return  ResponseHelper
                .ok(animalService.delete(ids)
                        .flatMap(animalSize -> Stream.of(animalSize.toResponse()))
                        .collect(Collectors.toList())
                );
    }
}
