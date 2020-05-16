package com.example.Kouvee.services;

import java.io.ByteArrayOutputStream;
import java.util.Date;

public interface PdfService {
    ByteArrayOutputStream procurementStruk(Long id);
    ByteArrayOutputStream transactionMonthly(Date start, Date end);
}
