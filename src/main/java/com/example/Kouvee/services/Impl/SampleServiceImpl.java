package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.sample.Sample;
import com.example.Kouvee.models.sample.SampleResponse;
import com.example.Kouvee.repositories.SampleRepository;
import com.example.Kouvee.services.SampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SampleServiceImpl implements SampleService {

    @Autowired
    SampleRepository sampleRepository;


    @Override
    public SampleResponse save(Sample sample) {
        return sampleRepository.save(sample).toResponse();
    }

}
