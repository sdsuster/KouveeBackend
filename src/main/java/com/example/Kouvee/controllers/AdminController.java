package com.example.Kouvee.controllers;


import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.notification.Notification;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.NotificationServiceImpl;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.example.Kouvee.constants.APIConstant.ADMIN;

@Api
@RestController
@RequestMapping(ADMIN)
public class AdminController {
    @Autowired
    UserServiceImpl userService;
    @Autowired
    NotificationServiceImpl notificationService;

    @PutMapping(APIConstant.SET_ROLE)
    public Response<UserResponse> setRole(@PathVariable Long id, @PathVariable String to, @Owner User user){
        return ResponseHelper.ok(userService.setRole(id, to).toResponse());
    }
    @GetMapping("notification")
    public Response<List<Notification>> notification(@Owner User user){
        return ResponseHelper.ok(notificationService.all().collect(Collectors.toList()));
    }
}