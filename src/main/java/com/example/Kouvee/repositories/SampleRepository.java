package com.example.Kouvee.repositories;

import com.example.Kouvee.models.sample.Sample;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SampleRepository extends JpaRepository<Sample, Long> {

}
