package com.example.Kouvee.controllers;

import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.PdfServiceImpl;
import com.example.Kouvee.utils.DateFormatter;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.util.Date;

@Api
@RestController
@RequestMapping(APIConstant.REPORT)
public class ReportController {
    @Autowired
    PdfServiceImpl pdfService;

    @GetMapping(value = APIConstant.REPORT_PROCUREMENT,produces = MediaType.APPLICATION_PDF_VALUE)
    public byte[] getReport(@PathVariable Long id, HttpServletResponse response){
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+id+".pdf\"");
        System.out.println("attachment; filename=\""+ DateFormatter.format(new Date()) +"-Procurement-"+id+".pdf\"");
        return pdfService.procurementStruk(id).toByteArray();
    }
}
