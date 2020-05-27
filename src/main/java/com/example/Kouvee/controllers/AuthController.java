package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.clicksend.models.SmsMessage;
import com.clicksend.models.SmsMessageBuilder;
import com.clicksend.models.SmsMessageCollection;
import com.clicksend.models.SmsMessageCollectionBuilder;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import com.example.Kouvee.utils.auth.JwtTokenUtil;
import com.google.api.gax.rpc.ApiException;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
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
    @PostMapping("messaging")
    public Response setTokenMSG(@RequestParam String token, @Owner User user){
        List<String> a = new ArrayList();
        a.add(token);
        try {
            FirebaseMessaging.getInstance().subscribeToTopic(a, "stock");
        }catch (FirebaseMessagingException e){
            e.printStackTrace();
        }

        return ResponseHelper.ok();
    }
    @DeleteMapping("messaging")
    public Response deleteTokenMSG(@RequestParam String token){
        List<String> a = new ArrayList();
        a.add(token);
        try {
            FirebaseMessaging.getInstance().unsubscribeFromTopic(a, "stock");
        }catch (FirebaseMessagingException e){
            e.printStackTrace();
        }

        return ResponseHelper.ok();
    }
    @GetMapping("messaging")
    public Response a(){


        Message message = Message.builder()
                .putData("id", String.valueOf(2)).putData("body", "aw").putData("title", "Stock Produk Habis").putData("image", "https://cdn2.tstatic.net/suryamalang/foto/bank/images/ucapan-selamat-idul-fitri.jpg").setTopic("stock").build();
        try {
            FirebaseMessaging.getInstance().send(message);
//            FirebaseMessaging.getInstance().send(message);
        }catch (FirebaseMessagingException e){
            e.printStackTrace();
        }
        return ResponseHelper.ok();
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
