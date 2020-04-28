package com.example.Kouvee.models.transaction;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.animal.AnimalResponse;
import com.example.Kouvee.models.base.BaseResponse;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class TransactionResponse  extends BaseResponse {
    private double totalDiscount;

    private double totalPayment;

    private String no;

    private String name;

    private String address;

    private String telp;

    private Date birthDate;

    private AnimalResponse animal;

    private UserResponse member;

    private UserResponse cashier;

    private UserResponse customerService;

    private double total;
}
