package com.example.Kouvee.models.report;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyTransaction {
    private String name;
    private double harga;

    public MonthlyTransaction(String name, long harga){
        this.name = name;
        this.harga = harga;
    }
}
