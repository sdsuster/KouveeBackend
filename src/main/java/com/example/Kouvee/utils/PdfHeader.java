package com.example.Kouvee.utils;


import com.example.Kouvee.services.Impl.FileServiceImpl;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import lombok.SneakyThrows;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.w3c.dom.css.Rect;

@Component
public class PdfHeader extends PdfPageEventHelper {
    @Autowired
    FileServiceImpl fileService = new FileServiceImpl();
    Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 12, BaseColor.BLACK);
    Font font3 = FontFactory.getFont(FontFactory.TIMES_BOLD, 14, BaseColor.BLACK);
    Font font2 = FontFactory.getFont(FontFactory.TIMES_BOLD, 24, BaseColor.ORANGE);

    private void drawLine(PdfWriter writer, Document document) throws DocumentException{
        PdfContentByte canvas = writer.getDirectContent();
        float y = writer.getVerticalPosition(true);

        canvas.setColorStroke(BaseColor.BLACK);
        canvas.moveTo(80, y - 15);
        canvas.lineTo(document.getPageSize().getWidth() - 80, y - 15);
        canvas.closePathStroke();
        document.add(new Paragraph("\n"));
    }

    @Override
    @SneakyThrows
    public void onStartPage(PdfWriter writer, Document document) {
//        super.onStartPage(writer, document);
        Rectangle pageSize= document.getPageSize();
        Rectangle rect = new Rectangle(pageSize.getWidth() - 65, pageSize.getHeight()-65, 65, document.topMargin());
        rect.enableBorderSide(1);
        rect.enableBorderSide(2);
        rect.enableBorderSide(4);
        rect.enableBorderSide(8);
        rect.setBorder(Rectangle.BOX);
        rect.setBorderWidth(1);
        rect.setBorderColor(BaseColor.BLACK);

        PdfPTable table = new PdfPTable(new float[]{1, 2});
        table.setWidthPercentage(100);
        table.setSpacingBefore(20);
         //first col
        byte[] a=fileService.downloadFile("default", "logo");
        Image img = Image.getInstance(a);;
        try{


            float scaler = ((document.getPageSize().getWidth() - document.leftMargin()
                    - document.rightMargin() ) / img.getWidth() * (1f/3f)) * 100;
            img.scalePercent(scaler);
            PdfPCell cell = new PdfPCell(img);
            cell.setBorder(Rectangle.NO_BORDER);
            table.addCell(cell);

            //second col
            Paragraph paragraph = new Paragraph();
            paragraph.add(new Chunk("K", font2));
            paragraph.add(new Chunk("ouvee ", font3));
            paragraph.add(new Chunk("P", font2));
            paragraph.add(new Chunk("et ", font3));
            paragraph.add(new Chunk("S", font2));
            paragraph.add(new Chunk("hop\n\n", font3));
            Chunk chunk = new Chunk("Jl. Moses Gatotkaca No. 22 Yogyakarta 55281\nTelp.(0274) 357735\nhttp://www.sayanghewan.com", font);
            paragraph.setFont(font);
            paragraph.add(chunk);

            cell = new PdfPCell(paragraph);
            cell.setBorder(Rectangle.NO_BORDER);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
//        cell.setFixedHeight(30);
//        cell.setBorder(Rectangle.);
//        cell.setColspan(2);
//        cell.addE
            table.addCell(cell);
            document.add(rect);
            document.add(table);
            drawLine(writer, document);
        }catch (Exception e){
            e.printStackTrace();
        }
    }


}
