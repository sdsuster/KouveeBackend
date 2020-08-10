package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product.ProductResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.ProductServiceImpl;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;

@Api
@RestController
@RequestMapping(APIConstant.FILE)
public class UploadFileController {

    @Autowired
    ProductServiceImpl productService;

    @Autowired
    UserServiceImpl userService;

    @PostMapping(APIConstant.PRODUCT_UPLOAD_IMAGE)
    public Response<ProductResponse> uploadProductImage(@RequestParam("file") MultipartFile file, @PathVariable Long id, @Owner User user, HttpServletResponse servletResponse){
        try{
            Product product = productService.uploadImage(file, id);
            return ResponseHelper.ok(product.toResponse());
        }catch (Exception e){
            e.printStackTrace();
            servletResponse.setStatus(HttpServletResponse.SC_NOT_MODIFIED);
            return ResponseHelper.status(HttpStatus.NOT_MODIFIED);
        }
    }
    @PostMapping(APIConstant.USER_UPLOAD_IMAGE)
    public Response<UserResponse> uploadUserImage(@RequestParam("file") MultipartFile file, @Customer User user, HttpServletResponse servletResponse){
        try{
            User ser = userService.uploadImage(file, user);
            return ResponseHelper.ok(ser.toResponse());
        }catch (Exception e){
            e.printStackTrace();
            servletResponse.setStatus(HttpServletResponse.SC_NOT_MODIFIED);
            return ResponseHelper.status(HttpStatus.NOT_MODIFIED);
        }
    }
}
