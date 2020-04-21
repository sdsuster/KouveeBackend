package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import com.example.Kouvee.utils.auth.JwtTokenUtil;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@Api
@RequestMapping(APIConstant.AUTH)
public class AuthController{

    @Autowired
    private UserServiceImpl userService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @PostMapping
    public Response<UserResponse> login(@RequestBody UserRequest user, HttpServletResponse response, HttpServletRequest request){
        UserResponse userResponse =  userService.login(user);
        if(userResponse == null){
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return ResponseHelper.status(HttpStatus.NOT_FOUND);
        }else if(!userResponse.isVerified()){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return ResponseHelper.status(HttpStatus.UNAUTHORIZED);
        }

        response.addHeader("Token", "Bearer " + jwtTokenUtil.generateToken(User.builder().
                username(user.getUsername()).build())); 

        return ResponseHelper.ok(userResponse);
    }
    @PostMapping(APIConstant.REGISTER)
    public Response<UserResponse> register(@RequestBody UserRequest user){
        return ResponseHelper.ok(userService.createUser(user));
    }

    @GetMapping
    public Response<UserResponse> refresh(@Nullable User user, HttpServletResponse response){
        if(user == null){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return  ResponseHelper.status(HttpStatus.UNAUTHORIZED);
        }
        response.addHeader("Token", "Bearer " + jwtTokenUtil.generateToken(User.builder().
                username(user.getUsername()).build()));
        return ResponseHelper.ok(user.toResponse());
    }

}
