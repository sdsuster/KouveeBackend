package com.example.Kouvee.models.sample;

import com.example.Kouvee.models.base.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import javax.persistence.Entity;
import javax.validation.constraints.NotNull;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sample extends BaseEntity<SampleResponse> {
    @NotNull
    private String nama;

    @Override
    public SampleResponse toResponse() {
        SampleResponse sampleResponse = SampleResponse.builder().build();
        BeanUtils.copyProperties(this, sampleResponse);

        return sampleResponse;
    }
}
