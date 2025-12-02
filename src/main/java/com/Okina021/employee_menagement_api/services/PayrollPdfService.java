package com.Okina021.employee_menagement_api.services;

import com.Okina021.employee_menagement_api.models.Payroll;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class PayrollPdfService {

    public ByteArrayInputStream generatePayrollPdf(Payroll payroll) {

        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font normalFont = new Font(Font.HELVETICA, 12);

            document.add(new Paragraph("Holerrite / Payroll", titleFont));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Employee: " + payroll.getEmployee().getFullName(), normalFont));
            document.add(new Paragraph("Month/Year: " + payroll.getMonth() + "/" + payroll.getYear(), normalFont));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("-------------------------------------"));
            document.add(new Paragraph("Base Salary: R$ " + payroll.getBaseSalary(), normalFont));
            document.add(new Paragraph("Hours Worked: " + payroll.getHoursWorked(), normalFont));
            document.add(new Paragraph("Extra Hours: " + payroll.getExtraHours(), normalFont));
            document.add(new Paragraph("Extra Hour Rate: R$ " + payroll.getExtraHourRate(), normalFont));
            document.add(new Paragraph("Gross Salary: R$ " + payroll.getGrossSalary(), normalFont));
            document.add(new Paragraph("Total Discounts: R$ " + payroll.getTotalDiscounts(), normalFont));
            document.add(new Paragraph("-------------------------------------"));
            document.add(new Paragraph("Net Salary: R$ " + payroll.getNetSalary(), titleFont));

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
