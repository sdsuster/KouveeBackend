package com.example.Kouvee.controllers;


import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.example.Kouvee.constants.APIConstant.ADMIN;

@Api
@RestController
@RequestMapping(ADMIN)
public class AdminController {
    @Autowired
    UserServiceImpl userService;

    @PutMapping(APIConstant.SET_ROLE)
    public Response<UserResponse> setRole(@PathVariable Long id, @PathVariable String to, @Owner User user){
        return ResponseHelper.ok(userService.setRole(id, to).toResponse());
    }
}