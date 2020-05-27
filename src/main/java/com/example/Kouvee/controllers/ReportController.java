package com.example.Kouvee.controllers;

import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.PdfServiceImpl;
import com.example.Kouvee.utils.DateFormatter;
import io.swagger.annotations.Api;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.util.Date;

@Api
@RestController
@RequestMapping(APIConstant.REPORT)
public class ReportController {
    @Autowired
    PdfServiceImpl pdfService;

    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @GetMapping(value = APIConstant.REPORT_PROCUREMENT)
    public byte[] getReport(@PathVariable Long id, HttpServletResponse response){
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+id+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+id+".pdf\"");
        return pdfService.procurementStruk(id).toByteArray();
    }
    @GetMapping(value = APIConstant.REPORT_TRANSACTION_MONTHLY)
    @SneakyThrows
    public byte[] getReport(@RequestParam String date, HttpServletResponse response){
        Date start = simpleDateFormat.parse(date);
        start.setDate(1);
        Date end = simpleDateFormat.parse(date);
        end.setDate(1);
        end.setMonth(end.getMonth() + 1);
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+date+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+date+".pdf\"");
        return pdfService.transactionMonthly(start, end).toByteArray();
    }
    @GetMapping(value = APIConstant.REPORT_PROCUREMENT_YEARLY)
    @SneakyThrows
    public byte[] getReport(@RequestParam int year, HttpServletResponse response){
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+year+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+year+".pdf\"");
        return pdfService.procurementYearly(year).toByteArray();
    }
    @GetMapping(value = APIConstant.REPORT_PROCUREMENT_MONTHLY)
    @SneakyThrows
    public byte[] getProcurementMonthlyReport(@RequestParam String date, HttpServletResponse response){
        Date start = simpleDateFormat.parse(date);
        start.setDate(1);
        Date end = simpleDateFormat.parse(date);
        end.setDate(1);
        end.setMonth(end.getMonth() + 1);
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+date+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+date+".pdf\"");
        return pdfService.procurementMonthly(start, end).toByteArray();
    }
    @GetMapping(value = APIConstant.REPORT_PRODUCT_POPULAR_YEARLY)
    @SneakyThrows
    public byte[] getProductPopular(@RequestParam int year, HttpServletResponse response){
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+year+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+year+".pdf\"");
        return pdfService.productPopularYearly(year).toByteArray();
    }
    @GetMapping(value = APIConstant.REPORT_SERVICE_POPULAR_YEARLY)
    @SneakyThrows
    public byte[] getServicePopular(@RequestParam int year, HttpServletResponse response){
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+year+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+year+".pdf\"");
        return pdfService.productServiceYearly(year).toByteArray();
    }
    @GetMapping(value = APIConstant.REPORT_TRANSACTION_YEARLY)
    @SneakyThrows
    public byte[] getYearlyIncome(@RequestParam int year, HttpServletResponse response){
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+year+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+year+".pdf\"");
        return pdfService.yearlyIncome(year).toByteArray();
    }
}
