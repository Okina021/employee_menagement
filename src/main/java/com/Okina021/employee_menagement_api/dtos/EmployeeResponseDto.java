package com.Okina021.employee_menagement_api.dtos;

import com.Okina021.employee_menagement_api.enums.JobPositions;
import com.Okina021.employee_menagement_api.models.Employee;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record EmployeeResponseDto(
        UUID id,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String fullName,
        String document,
        LocalDate birthDate,
        String email,
        String phoneNumber,
        JobPositions position,
        BigDecimal salary,
        AddressResponseDto address
) {
    public static EmployeeResponseDto fromEntity(Employee employee) {
        return new EmployeeResponseDto(employee.getId(),
                employee.getCreatedAt(),
                employee.getUpdatedAt(),
                employee.getFullName(),
                employee.getDocument(),
                employee.getBirthDate(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                employee.getPosition(),
                employee.getSalary(),
                AddressResponseDto.fromEntity(employee.getAddress()));
    }
}
