package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.sample.Sample;
import com.example.Kouvee.models.sample.SampleResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.SampleServiceImpl;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api
@RestController
@RequestMapping(APIConstant.SAMPLE)
public class SampleController {

    @Autowired
    SampleServiceImpl sampleService;

    @GetMapping
    public Response<Sample> get(@Owner User user){
        return ResponseHelper.ok(Sample.builder().nama("tes").build());
    }
    @PostMapping
    public Response<SampleResponse> post(Sample sample, @Customer User user){
        return ResponseHelper.ok(sampleService.save(sample));
    }
}
