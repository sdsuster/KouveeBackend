package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal_type.AnimalTypeResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import io.swagger.annotations.Api;
import org.hibernate.cfg.NotYetImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api
@RestController
@RequestMapping(APIConstant.USER)
public class UserController implements BaseController<UserRequest, UserResponse> {

    @Autowired
    UserServiceImpl userService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<UserResponse> find(@PathVariable Long id,@Owner User user) {

        return ResponseHelper.ok(userService.find(id).toResponse());
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<UserResponse> delete(@PathVariable Long id, @Owner User user) {

        return ResponseHelper.ok(userService.delete(id).toResponse());
    }

    @Override
    public Response<UserResponse> store(@RequestBody UserRequest obj, @Owner User user) {
        throw new NotYetImplementedException();
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<UserResponse> update(@PathVariable Long id, @RequestBody UserRequest obj,@Owner User user) {
        return ResponseHelper.ok(userService.update(id, obj).toResponse());
    }


    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<UserResponse>> searchByKeyword(@PathVariable String keyword, @Owner User user) {
        List<UserResponse> userResponses = new ArrayList<>();
        userService.searchByKeyword(keyword).forEach(user1 -> userResponses.add(user1.toResponse()));

        return ResponseHelper.ok(userResponses);
    }

    @Override
    @GetMapping
    public Response<List<UserResponse>> all(@Owner User user) {
        List<UserResponse> userResponses = new ArrayList<>();
        userService.all().forEach(user1 -> userResponses.add(user1.toResponse()));
        return ResponseHelper.ok(userResponses);
    }

    @Override
    public Response<List<UserResponse>> all(String sortBy, String orderBy, int offset, int limit,
                                            @RequestParam(required = false) String keyword,User user) {
        return null;
    }
}
