package com.Okina021.employee_menagement_api.dtos;

import java.math.BigDecimal;

public record PayrollRequestDto(
        int month,
        int year,
        BigDecimal hoursWorked,
        BigDecimal extraHours
) {}
