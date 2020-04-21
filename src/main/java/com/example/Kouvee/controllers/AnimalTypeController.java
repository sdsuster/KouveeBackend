package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal_size.AnimalSize;
import com.example.Kouvee.models.animal_size.AnimalSizeResponse;
import com.example.Kouvee.models.animal_type.AnimalType;
import com.example.Kouvee.models.animal_type.AnimalTypeRequest;
import com.example.Kouvee.models.animal_type.AnimalTypeResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.AnimalTypeServiceImpl;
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
@RequestMapping(APIConstant.ANIMAL_TYPE)
public class AnimalTypeController implements BaseController<AnimalTypeRequest, AnimalTypeResponse> {

    @Autowired
    AnimalTypeServiceImpl animalTypeService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<AnimalTypeResponse> find(@PathVariable Long id,@Customer User user) {

        return ResponseHelper.ok(animalTypeService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<AnimalTypeResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(animalTypeService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<AnimalTypeResponse> store(@RequestBody AnimalTypeRequest obj, @Customer User user) {
        return ResponseHelper.ok(animalTypeService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<AnimalTypeResponse> update(@PathVariable Long id, @RequestBody AnimalTypeRequest obj,@Customer User user) {
        return ResponseHelper.ok(animalTypeService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<AnimalTypeResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<AnimalTypeResponse> animalTypeResponses = new ArrayList<>();
        animalTypeService.searchByKeyword(keyword).forEach(animalType -> animalTypeResponses.add(animalType.toResponse()));

        return ResponseHelper.ok(animalTypeResponses);
    }

    @Override
    @GetMapping
    public Response<List<AnimalTypeResponse>> all(@Customer User user) {
        List<AnimalTypeResponse> animalTypeResponses = new ArrayList<>();
        animalTypeService.all().forEach(animalType -> animalTypeResponses.add(animalType.toResponse()));
        return ResponseHelper.ok(animalTypeResponses);
    }

    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<AnimalTypeResponse>> all(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {

        Page<AnimalType> page = animalTypeService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<AnimalTypeResponse> responseList = new ArrayList<>();
        page.filter(animalType -> animalType.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<AnimalTypeResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @PatchMapping
    public Response<List<AnimalTypeResponse>> delete(@RequestBody List<Long> ids, @Customer User user){
        return  ResponseHelper
                .ok(animalTypeService.delete(ids)
                        .flatMap(animalType -> Stream.of(animalType.toResponse()))
                        .collect(Collectors.toList())
                );
    }
}
