package com.example.Kouvee.models.transaction;

import com.example.Kouvee.models.animal.Animal;
import com.example.Kouvee.models.base.BaseEntity;
import com.example.Kouvee.models.user.User;
import lombok.Data;

import javax.persistence.*;
import java.util.Date;

@MappedSuperclass
@Data
public abstract class Transaction<T extends TransactionResponse> extends BaseEntity<T> {
    @Column(name = TransactionConstant.TOTAL_DISCOUNT)
    private double totalDiscount;

    @Column(name = TransactionConstant.TOTAL_PAYMENT)
    private double totalPayment;

    @Column(name = TransactionConstant.NO)
    private String no;

    @Column(name = TransactionConstant.NAME)
    private String name;

    @ManyToOne()
    @JoinColumn(name = TransactionConstant.ANIMAL_ID)
    private Animal animal;

    @Column(name = TransactionConstant.BIRTHDATE)
    private Date birthDate;


    @Column(name = TransactionConstant.TELP)
    private String telp;

    @Column(name = TransactionConstant.ADDRESS)
    private String address;

    @ManyToOne()
    @JoinColumn(name = TransactionConstant.MEMBER_ID)
    private User member;

    @ManyToOne()
    @JoinColumn(name = TransactionConstant.CASHIER_ID)
    private User cashier;

    @ManyToOne()
    @JoinColumn(name = TransactionConstant.CS_ID)
    private User customerService;

    @Column(name = TransactionConstant.TOTAL)
    private double total;
}
