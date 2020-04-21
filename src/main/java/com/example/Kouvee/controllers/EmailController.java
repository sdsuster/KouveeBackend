package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal.AnimalRequest;
import com.example.Kouvee.models.animal.AnimalResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.AnimalServiceImpl;
import com.example.Kouvee.services.Impl.EmailVerificationServiceImpl;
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
@RequestMapping(APIConstant.EMAIL)
public class EmailController  {

    @Autowired
    EmailVerificationServiceImpl emailVerificationService;

    @PostMapping(APIConstant.BASE_ID)
    public Response<Boolean> verify(@PathVariable String id) {

        return ResponseHelper.ok(emailVerificationService.verify(id));
    }
}
