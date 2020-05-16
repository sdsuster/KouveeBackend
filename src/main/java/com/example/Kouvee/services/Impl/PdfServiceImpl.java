package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.detail_producrement.DetailProcurement;
import com.example.Kouvee.models.procurement.Procurement;
import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.report.MonthlyTransaction;
import com.example.Kouvee.repositories.ProductTransactionRepository;
import com.example.Kouvee.services.PdfService;
import com.example.Kouvee.utils.CurrencyID;
import com.example.Kouvee.utils.DateFormatter;
import com.example.Kouvee.utils.PdfCellEventBorder;
import com.example.Kouvee.utils.PdfHeader;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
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
    ProductTransactionRepository productTransactionRepository;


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
            monthlyTransactionContent(document, monthlyTransactions);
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
        PdfPCell cell ;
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

    private void monthlyTransactionContent(Document document, List<MonthlyTransaction> monthlyTransactions) throws DocumentException{
        PdfPTable table = new PdfPTable(new float[]{2, 8,5});
        table.setWidthPercentage(90);
        newLine(document);
        newLine(document);
        //before detail content
        PdfPTable table_ = new PdfPTable(1);
        PdfPCell cell_ = new PdfPCell(new Paragraph("Bulan :" ,
                FontFactory.getFont(FontFactory.TIMES_ROMAN, 12)));
        cell_.setBorder(Rectangle.NO_BORDER);
        table_.setWidthPercentage(90);
        table_.addCell(cell_);
        document.add(table_);
        newLine(document);

        setTableHeader(table, new ArrayList<>(Arrays.asList("No", "Nama Produk", "Harga")));

        int i = 1;
        Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12);
        PdfPCell cell ;
        table.setHeaderRows(1);

        for (MonthlyTransaction d:
                monthlyTransactions) {
            table.addCell(getDefaultTableCell(new Paragraph(String.valueOf(i)), PdfPCell.ALIGN_CENTER));
            table.addCell(getDefaultTableCell(new Paragraph(d.getName(), font)));
            table.addCell(getDefaultTableCell(new Paragraph(CurrencyID.format(d.getHarga()), font)));
            i++;
        }

        document.add(table);
    }
    private PdfPCell getDefaultTableCell(Phrase element){
        PdfPCell cell = new PdfPCell(element);
        cell.setPadding(4);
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
