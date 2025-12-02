package com.Okina021.employee_menagement_api.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PayrollResponseDto(
        UUID id,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        int month,
        int year,
        BigDecimal baseSalary,
        BigDecimal hoursWorked,
        BigDecimal extraHours,
        BigDecimal extraHourRate,
        BigDecimal grossSalary,
        BigDecimal totalDiscounts,
        BigDecimal netSalary
) {}
