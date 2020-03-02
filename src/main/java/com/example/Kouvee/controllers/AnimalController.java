package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal.AnimalRequest;
import com.example.Kouvee.models.animal.AnimalResponse;
import com.example.Kouvee.models.supplier.SupplierRequest;
import com.example.Kouvee.models.supplier.SupplierResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.AnimalServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.ANIMAL)
public class AnimalController implements BaseController<AnimalRequest, AnimalResponse> {

    @Autowired
    AnimalServiceImpl animalService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<AnimalResponse> find(@PathVariable Long id,@Owner User user) {

        return ResponseHelper.ok(animalService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<AnimalResponse> delete(@PathVariable Long id, @Owner User user) {

        return ResponseHelper.ok(animalService.delete(id).toResponse());
    }

    @Override
    @PostMapping
    public Response<AnimalResponse> store(@RequestBody AnimalRequest obj, @Owner User user) {
        return ResponseHelper.ok(animalService.store(obj).toResponse());
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<AnimalResponse> update(@PathVariable Long id, @RequestBody AnimalRequest obj,@Owner User user) {
        return ResponseHelper.ok(animalService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<AnimalResponse>> searchByKeyword(@PathVariable String keyword, @Owner User user) {
        List<AnimalResponse> responses = new ArrayList<>();
        animalService.searchByKeyword(keyword).forEach(animalResponse -> responses.add(animalResponse.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    @GetMapping
    public Response<List<AnimalResponse>> all(@Owner User user) {
        List<AnimalResponse> responses = new ArrayList<>();
        animalService.all().stream().filter(animal -> animal.getDeletedAt() == null).forEach(animalResponse -> responses.add(animalResponse.toResponse()));
        return ResponseHelper.ok(responses);
    }

    @Override
    public Response<List<AnimalResponse>> all(String sortBy, String orderBy, int offset, int limit, String keyword, User user) {

        return null;
    }
}
