package com.yash.ohsb.service;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.pdf.PdfPTable;
import com.yash.ohsb.domain.Cart;
import com.yash.ohsb.domain.User;

public interface BillService {
    public byte[] generateBill(Cart cart, User user) throws DocumentException;
    public  void addCustomerDetails(Document document, User user) throws DocumentException;
    public void addTransactionDetails(Document document, Cart cart) throws DocumentException;
    public void addProductTable(Document document, Cart cart) throws DocumentException;
    public void addTableCell(PdfPTable table, String text, Font font);
    public void addTotal(Document document, Cart cart) throws DocumentException;
    public void addFooter(Document document) throws DocumentException;
    public void addHeader(Document document) throws DocumentException;
}
