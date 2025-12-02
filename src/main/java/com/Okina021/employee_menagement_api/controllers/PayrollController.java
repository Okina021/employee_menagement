package com.Okina021.employee_menagement_api.controllers;

import com.Okina021.employee_menagement_api.dtos.PayrollRequestDto;
import com.Okina021.employee_menagement_api.dtos.PayrollResponseDto;
import com.Okina021.employee_menagement_api.models.Employee;
import com.Okina021.employee_menagement_api.models.Payroll;
import com.Okina021.employee_menagement_api.repositories.EmployeeRepository;
import com.Okina021.employee_menagement_api.repositories.PayrollRepository;
import com.Okina021.employee_menagement_api.services.PayrollPdfService;
import com.Okina021.employee_menagement_api.services.PayrollService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payrolls")
public class PayrollController {

    private final PayrollService payrollService;
    private final EmployeeRepository employeeRepository;
    private final PayrollRepository payrollRepository;
    private final PayrollPdfService payrollPdfService;

    public PayrollController(
            PayrollService payrollService,
            EmployeeRepository employeeRepository,
            PayrollRepository payrollRepository, PayrollPdfService payrollPdfService
    ) {
        this.payrollService = payrollService;
        this.employeeRepository = employeeRepository;
        this.payrollRepository = payrollRepository;
        this.payrollPdfService = payrollPdfService;
    }

    @PostMapping("/generate/{employeeId}")
    public ResponseEntity<PayrollResponseDto> generatePayroll(
            @PathVariable UUID employeeId,
            @RequestBody PayrollRequestDto dto
    ) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Payroll payroll = payrollService.generatePayroll(
                employee,
                dto.month(),
                dto.year(),
                dto.hoursWorked(),
                dto.extraHours()
        );

        payrollRepository.save(payroll);

        PayrollResponseDto response = new PayrollResponseDto(
                payroll.getId(),
                payroll.getCreatedAt(),
                payroll.getUpdatedAt(),
                payroll.getMonth(),
                payroll.getYear(),
                payroll.getBaseSalary(),
                payroll.getHoursWorked(),
                payroll.getExtraHours(),
                payroll.getExtraHourRate(),
                payroll.getGrossSalary(),
                payroll.getTotalDiscounts(),
                payroll.getNetSalary()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/pdf/{payrollId}")
    public ResponseEntity<byte[]> downloadPayrollPdf(@PathVariable UUID payrollId) {

        Payroll payroll = payrollRepository.findById(payrollId)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));

        ByteArrayInputStream pdf = payrollPdfService.generatePayrollPdf(payroll);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=payroll-" + payrollId + ".pdf")
                .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                .body(pdf.readAllBytes());
    }
}
