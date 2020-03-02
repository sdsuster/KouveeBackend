package com.example.Kouvee.services;

import com.example.Kouvee.models.sample.Sample;
import com.example.Kouvee.models.sample.SampleResponse;

public interface SampleService {
    SampleResponse save(Sample sample);
}
