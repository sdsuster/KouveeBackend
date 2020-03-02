package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal_type.AnimalTypeRequest;
import com.example.Kouvee.models.animal_type.AnimalTypeResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.AnimalTypeServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.ANIMAL_TYPE)
public class AnimalTypeController implements BaseController<AnimalTypeRequest, AnimalTypeResponse> {

    @Autowired
    AnimalTypeServiceImpl animalTypeService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<AnimalTypeResponse> find(@PathVariable Long id,@Owner User user) {

        return ResponseHelper.ok(animalTypeService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<AnimalTypeResponse> delete(@PathVariable Long id, @Owner User user) {

        return ResponseHelper.ok(animalTypeService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<AnimalTypeResponse> store(@RequestBody AnimalTypeRequest obj, @Owner User user) {
        return ResponseHelper.ok(animalTypeService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<AnimalTypeResponse> update(@PathVariable Long id, @RequestBody AnimalTypeRequest obj,@Owner User user) {
        return ResponseHelper.ok(animalTypeService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<AnimalTypeResponse>> searchByKeyword(@PathVariable String keyword, @Owner User user) {
        List<AnimalTypeResponse> animalTypeResponses = new ArrayList<>();
        animalTypeService.searchByKeyword(keyword).forEach(animalType -> animalTypeResponses.add(animalType.toResponse()));

        return ResponseHelper.ok(animalTypeResponses);
    }

    @Override
    @GetMapping
    public Response<List<AnimalTypeResponse>> all(@Owner User user) {
        List<AnimalTypeResponse> animalTypeResponses = new ArrayList<>();
        animalTypeService.all().forEach(animalType -> animalTypeResponses.add(animalType.toResponse()));
        return ResponseHelper.ok(animalTypeResponses);
    }

    @Override
    public Response<List<AnimalTypeResponse>> all(String sortBy, String orderBy, int offset, int limit,
                                                  @RequestParam(required = false) String keyword, User user) {
        return null;
    }
}
