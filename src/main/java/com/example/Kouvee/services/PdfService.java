package com.example.Kouvee.services;

import java.io.ByteArrayOutputStream;
import java.util.Date;

public interface PdfService {
    ByteArrayOutputStream procurementStruk(Long id);
    ByteArrayOutputStream transactionMonthly(Date start, Date end);
    ByteArrayOutputStream procurementYearly(int year);
    ByteArrayOutputStream procurementMonthly(Date start, Date end);
    ByteArrayOutputStream productPopularYearly(int year);
    ByteArrayOutputStream productServiceYearly(int year);
    ByteArrayOutputStream yearlyIncome(int year);
    ByteArrayOutputStream notaProduk(long id);

}
