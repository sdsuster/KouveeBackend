package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal.AnimalResponse;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeRequest;
import com.example.Kouvee.models.animal_size.AnimalSizeResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.AnimalSizeServiceImpl;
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
@RequestMapping(APIConstant.ANIMAL_SIZE)
public class AnimalSizeController implements BaseController<AnimalSizeRequest, AnimalSizeResponse> {

    @Autowired
    AnimalSizeServiceImpl animalSizeService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<AnimalSizeResponse> find(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(animalSizeService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<AnimalSizeResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(animalSizeService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<AnimalSizeResponse> store(@RequestBody AnimalSizeRequest obj, @Customer User user) {
        return ResponseHelper.ok(animalSizeService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<AnimalSizeResponse> update(@PathVariable Long id, @RequestBody AnimalSizeRequest obj,@Customer User user) {
        return ResponseHelper.ok(animalSizeService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<AnimalSizeResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<AnimalSizeResponse> responses = new ArrayList<>();
        animalSizeService.searchByKeyword(keyword).stream().filter(animalSize -> animalSize.getDeletedAt() == null)
                .forEach(animalSize -> responses.add(animalSize.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping
    public Response<List<AnimalSizeResponse>> all(@Customer User user) {
        List<AnimalSizeResponse> responses = new ArrayList<>();
        animalSizeService.all().stream().filter(animalSize -> animalSize.getDeletedAt() ==null).forEach(animalSize -> responses.add(animalSize.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<AnimalSizeResponse>> all(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {

        Page<AnimalSize> page = animalSizeService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<AnimalSizeResponse> responseList = new ArrayList<>();
        page.filter(animalSize -> animalSize.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<AnimalSizeResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @PatchMapping
    public Response<List<AnimalSizeResponse>> delete(@RequestBody List<Long> ids, @Customer User user){
        return  ResponseHelper
                    .ok(animalSizeService.delete(ids)
                            .flatMap(animalSize -> Stream.of(animalSize.toResponse()))
                            .collect(Collectors.toList())
                    );
    }
}
