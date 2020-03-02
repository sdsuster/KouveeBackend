package com.example.Kouvee.models.sample;

import com.example.Kouvee.models.base.BaseResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SampleResponse extends BaseResponse {

    private String nama;
}
