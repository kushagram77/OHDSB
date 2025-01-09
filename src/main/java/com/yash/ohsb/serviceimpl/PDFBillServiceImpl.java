package com.yash.ohsb.serviceimpl;



import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.yash.ohsb.domain.Cart;
import com.yash.ohsb.domain.CartItem;
import com.yash.ohsb.domain.User;
import com.yash.ohsb.service.BillService;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class PDFBillServiceImpl implements BillService {

    public byte[] generateBill(Cart cart, User user) throws DocumentException {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, outputStream);
            document.open();

            // Add header
            addHeader(document);

            // Add customer details
            addCustomerDetails(document, user);

            // Add transaction details
            addTransactionDetails(document, cart);

            // Add product table
            addProductTable(document, cart);

            // Add total
            addTotal(document, cart);

            // Add footer
            addFooter(document);

            document.close();
            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF", e);
        }
    }

    public void addHeader(Document document) throws DocumentException {
        Font titleFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD);
        Paragraph title = new Paragraph("Payment Receipt", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20f);
        document.add(title);
    }

    public void addCustomerDetails(Document document, User user) throws DocumentException {
        Font headerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
        Font normalFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);

        document.add(new Paragraph("Customer Details:", headerFont));
        document.add(new Paragraph("Name: " + user.getName(), normalFont));
        document.add(new Paragraph("Email: " + user.getEmail(), normalFont));
//        document.add(new Paragraph("Phone: " + user.getPhone(), normalFont));
        //document.add(new Paragraph("Address: " + user.getAddress(), normalFont));
        document.add(Chunk.NEWLINE);
    }

    public void addTransactionDetails(Document document, Cart cart) throws DocumentException {
        Font headerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
        Font normalFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        document.add(new Paragraph("Transaction Details:", headerFont));
        document.add(new Paragraph("Transaction ID: " + cart.getId(), normalFont));
        document.add(new Paragraph("Date: " + dateFormat.format(new Date()), normalFont));
        document.add(Chunk.NEWLINE);
    }

    public void addProductTable(Document document, Cart cart) throws DocumentException {
        PdfPTable table = new PdfPTable(5); // 5 columns
        table.setWidthPercentage(100);
        table.setSpacingBefore(10f);
        table.setSpacingAfter(10f);

        // Set column widths
        float[] columnWidths = {0.3f, 1.5f, 0.7f, 0.7f, 0.7f};
        table.setWidths(columnWidths);

        // Add table headers
        Font headerFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
        addTableCell(table, "Sr No", headerFont);
        addTableCell(table, "Product", headerFont);
        addTableCell(table, "Quantity", headerFont);
        addTableCell(table, "Price (₹)", headerFont);
        addTableCell(table, "Total (₹)", headerFont);

        // Add table rows
        Font normalFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);
        int srNo = 1;
        for (CartItem item : cart.getItems()) {
            addTableCell(table, String.valueOf(srNo++), normalFont);
            addTableCell(table, item.getProduct().getName(), normalFont);
            addTableCell(table, String.valueOf(item.getQuantity()), normalFont);
            addTableCell(table, String.format("%.2f", item.getPrice()), normalFont);
            addTableCell(table, String.format("%.2f", item.getPrice() * item.getQuantity()), normalFont);
        }

        document.add(table);
    }

    public void addTableCell(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setPadding(5);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(cell);
    }

    public void addTotal(Document document, Cart cart) throws DocumentException {
        Font boldFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
        Paragraph total = new Paragraph(
                String.format("Total Amount: ₹%.2f", cart.getTotal()),
                boldFont
        );
        total.setAlignment(Element.ALIGN_RIGHT);
        total.setSpacingBefore(10f);
        document.add(total);
    }

    public void addFooter(Document document) throws DocumentException {
        Font normalFont = new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC);
        Paragraph footer = new Paragraph("Thank you for your business!", normalFont);
        footer.setAlignment(Element.ALIGN_CENTER);
        footer.setSpacingBefore(30f);
        document.add(footer);
    }
}