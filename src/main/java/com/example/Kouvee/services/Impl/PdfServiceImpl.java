package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.example.Kouvee.models.detail_service_transaction.DetailServiceTransaction;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.product_transaction.ProductTransaction;
import com.example.Kouvee.models.report.MonthlyTransaction;
import com.example.Kouvee.models.service_price.ServicePrice;
import com.example.Kouvee.models.service_transaction.ServiceTransaction;
import com.example.Kouvee.repositories.DetailProcurementRepository;
import com.example.Kouvee.repositories.ProcurementRepository;
import com.example.Kouvee.repositories.ProductTransactionRepository;
import com.example.Kouvee.repositories.ServiceTransactionRepository;
import com.example.Kouvee.services.PdfService;
import com.example.Kouvee.services.ProductTransactionService;
import com.example.Kouvee.utils.CurrencyID;
import com.example.Kouvee.utils.DateFormatter;
import com.example.Kouvee.utils.PdfCellEventBorder;
import com.example.Kouvee.utils.PdfHeader;
import com.google.common.collect.Table;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.YearMonth;
import java.util.*;
import java.util.List;

@Service
public class PdfServiceImpl implements PdfService {

    @Autowired
    FileServiceImpl fileService;

    @Autowired
    PdfHeader pdfHeader;

    @Autowired
    ProcurementServiceImpl procurementService;
    @Autowired
    ProductTransactionServiceImpl productTransactionService;


    @Autowired
    ProductTransactionRepository productTransactionRepository;

    @Autowired
    ProcurementRepository procurementRepository;

    @Autowired
    ServiceTransactionRepository serviceTransactionRepository;

    @Override
    public ByteArrayOutputStream procurementStruk(Long id) {
        Procurement procurement = procurementService.find(id);

        Document document = new Document(PageSize.A4, 80, 80, 80, 80);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();

            newLine(document);
            setTitle(document, "Surat Pemesanan");

            procurementHeader(document, procurement);


            procurementContent(document, procurement);

            setFooterDate(pdfWriter, document);

            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }

    @Override
    public ByteArrayOutputStream transactionMonthly(Date start, Date end) {
        List<MonthlyTransaction> monthlyTransactions = productTransactionRepository.getMonthlyReport(start,end);
        List<MonthlyTransaction> monthlySTransactions = serviceTransactionRepository.getMonthlyReport(start,end);

        Document document = new Document(PageSize.A4, 80, 80, 80, 80);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();
//
            newLine(document);
            setTitle(document, "LAPORAN PENDAPATAN BULANAN");
//
//            procurementHeader(document, procurement);
//
//
            monthlyTransactionContent(document, start, monthlyTransactions, monthlySTransactions);
//
            setFooterDate(pdfWriter, document);

            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }
    @Override
    public ByteArrayOutputStream productPopularYearly(int year) {
        Date d1 =new Date(year-1900, Calendar.JANUARY, 1);
        Date d2 =new Date(year-1900, Calendar.FEBRUARY, 1);
        List<MonthlyTransaction> list = new ArrayList<>();
        for(int i = 0;i<12;i++){
            List<MonthlyTransaction> buf = productTransactionRepository.getMonthlyPopular(d1, d2);
            MonthlyTransaction max = buf.stream().max((o1, o2) ->  (int)(o1.getHarga() - o2.getHarga())).orElse(new MonthlyTransaction("-", 0));
            d1.setMonth(d2.getMonth());
            d2.setMonth(d2.getMonth() + 1);
            list.add(max);
        }
        Document document = new Document(PageSize.A4, 80, 80, 80, 80);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();
//
            newLine(document);
            setTitle(document, "LAPORAN PRODUK TERLARIS");
//
//            procurementHeader(document, procurement);
//
//
            yearlyProductPopular(document, d1, list);
//
            setFooterDate(pdfWriter, document);

            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }
    @Override
    public ByteArrayOutputStream productServiceYearly(int year) {
        Date d1 =new Date(year-1900, Calendar.JANUARY, 1);
        Date d2 =new Date(year-1900, Calendar.FEBRUARY, 1);
        List<MonthlyTransaction> list = new ArrayList<>();
        for(int i = 0;i<12;i++){
            List<MonthlyTransaction> buf = serviceTransactionRepository.getMonthlyPopular(d1, d2);
            MonthlyTransaction max = buf.stream().max((o1, o2) ->  (int)(o1.getHarga() - o2.getHarga())).orElse(new MonthlyTransaction("-", 0));
            d1.setMonth(d2.getMonth());
            d2.setMonth(d2.getMonth() + 1);
            list.add(max);
        }
        Document document = new Document(PageSize.A4, 80, 80, 80, 80);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();
//
            newLine(document);
            setTitle(document, "LAPORAN JASA LAYANAN TERLARIS");
//
//            procurementHeader(document, procurement);
//
//
            yearlyServicePopular(document, d1, list);
//
            setFooterDate(pdfWriter, document);

            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }

    @Override
    public ByteArrayOutputStream notaProduk(long id) {

        ProductTransaction productTransaction = productTransactionRepository.findById(id).get();

        Document document = new Document(PageSize.A4, 80, 80, 80, 80);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();
//
            newLine(document);
            setTitle(document, "NOTA LUNAS");

            PdfPTable table = new PdfPTable(1);
            table.setWidthPercentage(90);

            Paragraph paragraph = new Paragraph(new SimpleDateFormat("dd MMM yyyy HH:mm").format(productTransaction.getCreated()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12));
//        paragraph.setPaddingTop(y-minY-32);
            paragraph.setAlignment(Element.ALIGN_RIGHT);
            PdfPCell cell = new PdfPCell();
            cell.addElement(paragraph);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            paragraph = new Paragraph(productTransaction.getNo(),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12));
            cell = new PdfPCell();
            cell.addElement(paragraph);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            document.add(table);

            table = new PdfPTable(new float[]{8, 4});
            table.setWidthPercentage(90);
            cell = new PdfPCell();
            String name = productTransaction.getMember() == null? productTransaction.getName() : productTransaction.getMember().getName();
            cell.addElement(new Paragraph(String.format("Member : %s (%s - %s)", name, productTransaction.getAnimal().getName(), productTransaction.getAnimal().getType().getName()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            cell = new PdfPCell();
            paragraph = new Paragraph(String.format("Telepon\t: %s", productTransaction.getMember()==null?productTransaction.getTelp():productTransaction.getMember().getTelephone()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12));
            cell.addElement(paragraph);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            cell = new PdfPCell();
            cell.addElement(new Paragraph(String.format("CS\t: %s", productTransaction.getCustomerService().getName()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            cell = new PdfPCell();
            cell.addElement(new Paragraph(String.format("Kasir\t: %s", productTransaction.getCashier().getName()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            document.add(table);

            newLine(document);
            PdfHeader.drawLine(pdfWriter, document);
            paragraph  = new Paragraph("Produk", FontFactory.getFont(FontFactory.TIMES_BOLD, 16 ));
            paragraph.setAlignment(Element.ALIGN_CENTER);
            document.add(paragraph);
            PdfHeader.drawLine(pdfWriter, document);
            newLine(document);
            productTransactionContent(document, productTransaction);
//
            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }
    public ByteArrayOutputStream notaService(long id) {

        ServiceTransaction serviceTransaction = serviceTransactionRepository.findById(id).get();

        Document document = new Document(PageSize.A4, 80, 80, 80, 80);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();
//
            newLine(document);
            setTitle(document, "NOTA LUNAS");

            PdfPTable table = new PdfPTable(1);
            table.setWidthPercentage(90);

            Paragraph paragraph = new Paragraph(new SimpleDateFormat("dd MMM yyyy HH:mm").format(serviceTransaction.getCreated()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12));
//        paragraph.setPaddingTop(y-minY-32);
            paragraph.setAlignment(Element.ALIGN_RIGHT);
            PdfPCell cell = new PdfPCell();
            cell.addElement(paragraph);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            paragraph = new Paragraph(serviceTransaction.getNo(),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12));
            cell = new PdfPCell();
            cell.addElement(paragraph);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            document.add(table);

            table = new PdfPTable(new float[]{8, 4});
            table.setWidthPercentage(90);
            cell = new PdfPCell();
            String name = serviceTransaction.getMember() == null? serviceTransaction.getName() : serviceTransaction.getMember().getName();
            cell.addElement(new Paragraph(String.format("Member : %s (%s - %s)", name, serviceTransaction.getAnimal().getName(), serviceTransaction.getAnimal().getType().getName()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            cell = new PdfPCell();
            paragraph = new Paragraph(String.format("Telepon\t: %s", serviceTransaction.getMember()==null?serviceTransaction.getTelp():serviceTransaction.getMember().getTelephone()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12));
            cell.addElement(paragraph);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            cell = new PdfPCell();
            cell.addElement(new Paragraph(String.format("CS\t: %s", serviceTransaction.getCustomerService().getName()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            cell = new PdfPCell();
            cell.addElement(new Paragraph(String.format("Kasir\t: %s", serviceTransaction.getCashier().getName()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            document.add(table);

            newLine(document);
            PdfHeader.drawLine(pdfWriter, document);
            paragraph  = new Paragraph("Layanan", FontFactory.getFont(FontFactory.TIMES_BOLD, 16 ));
            paragraph.setAlignment(Element.ALIGN_CENTER);
            document.add(paragraph);
            PdfHeader.drawLine(pdfWriter, document);
            newLine(document);
            serviceTransactionContent(document, serviceTransaction);
//
            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }
    @Override

    public ByteArrayOutputStream yearlyIncome(int year) {
        Date d1 =new Date(year-1900, Calendar.JANUARY, 1);
        Date d2 =new Date(year-1900, Calendar.FEBRUARY, 1);
        List<MonthlyTransaction> list = new ArrayList<>();
        List<MonthlyTransaction> list2 = new ArrayList<>();
        for(int i = 0;i<12;i++){
            MonthlyTransaction buf = productTransactionRepository.getMonthlyTotal(d1, d2).orElse(new MonthlyTransaction("", 0));
            MonthlyTransaction buf2 = serviceTransactionRepository.getMonthlyIncome(d1, d2);
//            MonthlyTransaction max = buf.stream().max((o1, o2) ->  (int)(o1.getHarga() - o2.getHarga())).orElse(new MonthlyTransaction("-", 0));
            d1.setMonth(d2.getMonth());
            d2.setMonth(d2.getMonth() + 1);
            list.add(buf);
            list2.add(buf2);
        }
        Document document = new Document(PageSize.A4, 80, 80, 80, 80);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();
//
            newLine(document);
            setTitle(document, "LAPORAN PENDAPATAN TAHUNAN");
//
//            procurementHeader(document, procurement);
//
//
            yearlyIncome(document, d1, list, list2);
//
            setFooterDate(pdfWriter, document);

            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }
    @Override
    public ByteArrayOutputStream procurementYearly(int year) {
        Date d1 =new Date(year-1900, Calendar.JANUARY, 1);
        Date d2 =new Date(year-1900, Calendar.FEBRUARY, 1);
        List<MonthlyTransaction> list = new ArrayList<>();
        for(int i = 0;i<12;i++){
            MonthlyTransaction buf = procurementRepository.getMonthlyReport(d1, d2);
            buf.setName(YearMonth.of(year, i+1).getMonth().name());
            d1.setMonth(d2.getMonth());
            d2.setMonth(d2.getMonth() + 1);
            list.add(buf);
        }
        Document document = new Document(PageSize.A4, 80, 80, 80, 80);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();
//
            newLine(document);
            setTitle(document, "LAPORAN PENGADAAN TAHUNAN");
//
//            procurementHeader(document, procurement);
//
//
            yearlyProcurement(document, d1, list);
//
            setFooterDate(pdfWriter, document);

            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }

    @Override
    public ByteArrayOutputStream procurementMonthly(Date start, Date end) {
        List<MonthlyTransaction> monthlyTransactions = procurementRepository.getMonthlyDetailReport(start,end);

        Document document = new Document(PageSize.A4, 80, 80, 80, 80);

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            PdfWriter pdfWriter = PdfWriter.getInstance(document, byteArrayOutputStream);
            pdfWriter.setPageEvent(pdfHeader);

            document.open();
//
            newLine(document);
            setTitle(document, "LAPORAN PENGADAAN BULANAN");
//
//            procurementHeader(document, procurement);
//
//
            monthlyProcurementContent(document, start, monthlyTransactions);
//
            setFooterDate(pdfWriter, document);

            document.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return byteArrayOutputStream;
    }

    private void setTableHeader(PdfPTable table, List<String> list){
        list.forEach(s -> {
            PdfPCell cell = new PdfPCell(new Paragraph(s, FontFactory.getFont(FontFactory.TIMES_BOLD, 12)));
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setPadding(8);
            table.addCell(cell);
        });
    }

    private void serviceTransactionContent(Document document, ServiceTransaction transaction) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 7,5,4,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);


        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Nama Layanan", "Harga", "Jumlah", "Subtotal")));

        int i = 1;
        double t= 0d;
        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        table.setHeaderRows(1);

        for (DetailServiceTransaction d:
                transaction.getDetailServiceTransactionList()) {
            ServicePrice product = d.getServicePrice();
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(product.getService().getName() + " " + product.getType().getName() + " " + product.getSize().getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getServicePrice().getPrice()), font), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(d.getTotalItem()), font)));

            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getTotalItem()*product.getPrice()), font)));
            t += d.getTotalItem()* product.getPrice();
            i++;
        }

        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("Sub Total")));
        table.addCell(getNoBorderCell(new Paragraph(CurrencyID.format(t), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11))));

        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("Diskon")));
        table.addCell(getNoBorderCell(new Paragraph(CurrencyID.format(transaction.getTotalDiscount()), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11))));

        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("Total")));
        table.addCell(getNoBorderCell(new Paragraph(CurrencyID.format(t-transaction.getTotalDiscount()), FontFactory.getFont(FontFactory.TIMES_ROMAN, 11))));
        document.add(table);
    }
    private void productTransactionContent(Document document, ProductTransaction transaction) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 7,5,4,6});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);


        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Nama Produk", "Harga", "Jumlah", "Subtotal")));

        int i = 1;
        double t= 0d;
        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        table.setHeaderRows(1);

        for (DetailProductTransaction d:
                transaction.getDetailProductTransactionList()) {
            Product product = d.getProduct();
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(product.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getProduct().getPrice()), font), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(d.getTotalItem()), font)));

            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getTotalItem()*product.getPrice()), font)));
            t += d.getTotalItem()* product.getPrice();
            i++;
        }

        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("Sub Total")));
        table.addCell(getNoBorderCell(new Paragraph(CurrencyID.format(t), FontFactory.getFont(FontFactory.TIMES_ROMAN, 10))));

        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("Diskon")));
        table.addCell(getNoBorderCell(new Paragraph(CurrencyID.format(transaction.getTotalDiscount()), FontFactory.getFont(FontFactory.TIMES_ROMAN, 10))));

        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("")));
        table.addCell(getNoBorderCell(new Paragraph("Total")));
        table.addCell(getNoBorderCell(new Paragraph(CurrencyID.format(t-transaction.getTotalDiscount()), FontFactory.getFont(FontFactory.TIMES_ROMAN, 10))));
        document.add(table);
    }

    private void procurementContent(Document document, Procurement procurement) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 8,5,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);
        //before detail content
        PdfPTable table_ = new PdfPTable(1);
        PdfPCell cell_ = new PdfPCell(new Paragraph("Mohon untuk segera disediakan produk-produk berikut ini :",
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.setWidthPercentage(90);
        table_.addCell(cell_);
        document.add(table_);
        newLine(document);

        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Nama Produk", "Satuan", "Jumlah")));

        int i = 1;
        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        table.setHeaderRows(1);

        for (DetailProcurement d:
                procurement.getDetailProcurementList()) {
            Product product = d.getProduct();
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(product.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(product.getUnit(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(d.getTotalItem()), font), PdfPCell.ALIGN_CENTER));
            i++;
        }

        document.add(table);
    }

    private void monthlyTransactionContent(Document document, Date start, List<MonthlyTransaction> monthlyTransactions, List<MonthlyTransaction> monthlySTransactions) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);
        //before detail content
        PdfPTable table_ = new PdfPTable(1);
        PdfPCell cell_ = new PdfPCell(new Paragraph("Bulan : "+ YearMonth.of(start.getYear() + 1900, start.getMonth() + 1).getMonth(),
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.addCell(cell_);
        cell_ = new PdfPCell(new Paragraph("Tahun : "+ YearMonth.of(start.getYear() + 1900, start.getMonth()).getYear(),
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.addCell(cell_);
        table_.setWidthPercentage(90);
        document.add(table_);
        newLine(document);
        newLine(document);


        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Nama Jasa Layanan", "Harga")));



        int i = 1;

        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        PdfPCell cell ;
        table.setHeaderRows(1);
        double price = 0d;
        for (MonthlyTransaction d:
                monthlySTransactions) {
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(d.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getHarga()), font)));
            i++;
            price+=d.getHarga();
        }

        document.add(table);

        setHarga(document, price);
        newLine(document);

        table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);

        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Nama Produk", "Harga")));

        table.setHeaderRows(1);
        price = 0d;
        for (MonthlyTransaction d:
                monthlyTransactions) {
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(d.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getHarga()), font)));
            price+=d.getHarga();
            i++;
        }
        document.add(table);
        setHarga(document, price);
    }

    private void monthlyProcurementContent(Document document, Date start, List<MonthlyTransaction> monthlySTransactions) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);
        //before detail content
        PdfPTable table_ = new PdfPTable(1);
        PdfPCell cell_ = new PdfPCell(new Paragraph("Bulan : "+ YearMonth.of(start.getYear() + 1900, start.getMonth() + 1).getMonth(),
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.addCell(cell_);
        cell_ = new PdfPCell(new Paragraph("Tahun : "+ YearMonth.of(start.getYear() + 1900, start.getMonth()).getYear(),
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.addCell(cell_);
        table_.setWidthPercentage(90);
        document.add(table_);
        newLine(document);
        newLine(document);


        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Nama Produk", "Harga")));



        int i = 1;

        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        table.setHeaderRows(1);
        double price = 0d;
        for (MonthlyTransaction d:
                monthlySTransactions) {
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(d.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getHarga()), font)));
            i++;
            price+=d.getHarga();
        }

        document.add(table);

        setHarga(document, price);
    }
    private void yearlyProcurement(Document document, Date start, List<MonthlyTransaction> monthlyTransactions) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);
        //before detail content
        PdfPTable table_ = new PdfPTable(1);
        PdfPCell cell_ = new PdfPCell(new Paragraph("Tahun : "+ YearMonth.of(start.getYear() + 1900 , 1).getYear(),
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.addCell(cell_);
        table_.setWidthPercentage(90);
        document.add(table_);
        newLine(document);
        newLine(document);


        int i = 1;

        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        PdfPCell cell ;
        table.setHeaderRows(1);
        double price = 0d;

        table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);

        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Bulan", "Jumlah Pengeluaran")));

        table.setHeaderRows(1);
        price = 0d;
        for (MonthlyTransaction d:
                monthlyTransactions) {
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(d.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getHarga()), font)));
            price+=d.getHarga();
            i++;
        }
        document.add(table);
        setHarga(document, price);
    }
    private void yearlyProductPopular(Document document, Date start, List<MonthlyTransaction> monthlyTransactions) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);
        //before detail content
        PdfPTable table_ = new PdfPTable(1);
        PdfPCell cell_ = new PdfPCell(new Paragraph("Tahun : "+ YearMonth.of(start.getYear()+1900 , 1).getYear(),
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.addCell(cell_);
        table_.setWidthPercentage(90);
        document.add(table_);
        newLine(document);
        newLine(document);


        int i = 1;

        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        PdfPCell cell ;
        table.setHeaderRows(1);

        table = new PdfPTable(new float[]{2, 5, 8,5});
        table.setWidthPercentage(90);

        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Bulan", "Nama Produk", "Jumlah Penjualan")));

        table.setHeaderRows(1);
        for (MonthlyTransaction d:
                monthlyTransactions) {
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(YearMonth.of(0,i).getMonth().name()), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(d.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf((int)d.getHarga()), font), PdfPCell.ALIGN_CENTER));
            i++;
        }
        document.add(table);
    }
    private void yearlyServicePopular(Document document, Date start, List<MonthlyTransaction> monthlyTransactions) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);
        //before detail content
        PdfPTable table_ = new PdfPTable(1);
        PdfPCell cell_ = new PdfPCell(new Paragraph("Tahun : "+ YearMonth.of(start.getYear()+1900 , 1).getYear(),
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.addCell(cell_);
        table_.setWidthPercentage(90);
        document.add(table_);
        newLine(document);
        newLine(document);


        int i = 1;

        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        PdfPCell cell ;
        table.setHeaderRows(1);

        table = new PdfPTable(new float[]{2, 5, 8,5});
        table.setWidthPercentage(90);

        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Bulan", "Nama Layanan", "Jumlah Penjualan")));

        table.setHeaderRows(1);
        for (MonthlyTransaction d:
                monthlyTransactions) {
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(YearMonth.of(0,i).getMonth().name()), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(d.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf((int)d.getHarga()), font), PdfPCell.ALIGN_CENTER));
            i++;
        }
        document.add(table);
    }
    private void yearlyIncome(Document document, Date start, List<MonthlyTransaction> monthlyTransactions, List<MonthlyTransaction> monthlyTransactionsS) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);
        //before detail content
        PdfPTable table_ = new PdfPTable(1);
        PdfPCell cell_ = new PdfPCell(new Paragraph("Tahun : "+ YearMonth.of(start.getYear()+1900 , 1).getYear(),
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.addCell(cell_);
        table_.setWidthPercentage(90);
        document.add(table_);
        newLine(document);
        newLine(document);


        int i = 1;

        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        table.setHeaderRows(1);

        table = new PdfPTable(new float[]{2, 5, 5,5,5});
        table.setWidthPercentage(90);

        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Bulan","Jasa Layanan", "Produk", "Total")));

        table.setHeaderRows(1);
        for (MonthlyTransaction d:
                monthlyTransactions) {
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(YearMonth.of(0,i).getMonth().name())));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getHarga()), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(monthlyTransactionsS.get(i-1).getHarga()), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getHarga() + monthlyTransactionsS.get(i-1).getHarga()), font)));
            i++;
        }
        document.add(table);
    }
    private PdfPCell getDefaultTableCell(Phrase element){
        PdfPCell cell = new PdfPCell(element);
        cell.setPadding(4);
        return cell;
    }
    private PdfPCell getNoBorderCell(Phrase element){
        PdfPCell cell = new PdfPCell(element);
        cell.setPadding(4);
        cell.setBorder(Rectangle.NO_BORDER);
        return cell;
    }

    private PdfPCell getDefaultTableCell(Phrase element, int align){
        PdfPCell cell = getDefaultTableCell(element);
        cell.setHorizontalAlignment(align);
        return cell;
    }
    private void procurementHeader(Document document, Procurement procurement) throws DocumentException{
        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(90);

        //left header
        PdfPTable leftTable = new PdfPTable(1);
        String stringBuf = String.format("Kepada Yth:");
        Font fontBuf = FontFactory.getFont(FontFactory.TIMES_ROMAN, 11);
        Paragraph pBuf = new Paragraph(stringBuf, fontBuf);
        pBuf.setLeading(8);
        PdfPCell cell = new PdfPCell();
        cell.addElement(pBuf);
        cell.addElement(new Paragraph(procurement.getSupplier().getName(), fontBuf));
        cell.addElement(new Paragraph(procurement.getSupplier().getAddress(), fontBuf));
        cell.addElement(new Paragraph(procurement.getSupplier().getTelephone(), fontBuf));

        cell.setBorder(Rectangle.NO_BORDER);
        cell.setCellEvent(new PdfCellEventBorder.DashedBorder(PdfPCell.LEFT | PdfPCell.RIGHT));
        cell.setCellEvent(new PdfCellEventBorder.DashedBorder(PdfPCell.TOP | PdfPCell.BOTTOM));
        emptyRowWithNoBorder(leftTable);
        emptyRowWithNoBorder(leftTable);
        cell.setPadding(8);
        leftTable.addCell(cell);
        cell = new PdfPCell(leftTable);
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(0);
        table.addCell(cell);

        //right header
        Paragraph paragraph = new Paragraph(String.format("No : %s\n\nTanggal : %s", procurement.getNoPO(),
                DateFormatter.format(procurement.getConfirmationDate())), FontFactory.getFont(FontFactory.TIMES_BOLD, 11));
        paragraph.setAlignment(Element.ALIGN_RIGHT);
        cell = new PdfPCell(paragraph);
        cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
        cell.setBorder(Rectangle.NO_BORDER);
        table.addCell(cell);

        newLine(document);
        document.add(table);
    }

    private void setFooterDate(PdfWriter writer, Document document) throws DocumentException{
        float y = writer.getVerticalPosition(true);
        float minY =  document.bottomMargin();

        while ((y - minY) > 66){
            newLine(document);
            y = writer.getVerticalPosition(true);
        }
        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(90);

        Paragraph paragraph = new Paragraph("Dicetak tanggal "+DateFormatter.format(new Date()),
                    FontFactory.getFont(FontFactory.TIMES_ROMAN, 12));
//        paragraph.setPaddingTop(y-minY-32);
        paragraph.setAlignment(Element.ALIGN_RIGHT);
        PdfPCell cell = new PdfPCell();
        cell.addElement(paragraph);
        cell.setBorder(Rectangle.NO_BORDER);
        table.addCell(cell);

        document.add(table);
    }
    private void setHarga(Document document, Double price) throws DocumentException{
        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(90);

        Paragraph paragraph = new Paragraph("Total "+CurrencyID.format(price),
                FontFactory.getFont(FontFactory.TIMES_BOLD, 16));
//        paragraph.setPaddingTop(y-minY-32);
        paragraph.setAlignment(Element.ALIGN_RIGHT);
        PdfPCell cell = new PdfPCell();
        cell.addElement(paragraph);
        cell.setBorder(Rectangle.NO_BORDER);
        table.addCell(cell);

        document.add(table);
    }

    private void emptyRowWithNoBorder(PdfPTable table){
        PdfPCell cell = new PdfPCell(new Paragraph("\n"));
        cell.setBorder(Rectangle.NO_BORDER);
        table.addCell(cell);
    }
    private void newLine(Document document) throws DocumentException{
        document.add(new Paragraph("\n"));
    }
    private void setTitle(Document document, String title) throws DocumentException {
        Paragraph paragraph =new Paragraph(title, FontFactory.getFont(FontFactory.TIMES_BOLD, 16));
        paragraph.setAlignment(Element.ALIGN_CENTER);
        document.add(paragraph);
    }
}
