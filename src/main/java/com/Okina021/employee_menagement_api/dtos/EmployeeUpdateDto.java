package com.Okina021.employee_menagement_api.dtos;

import com.Okina021.employee_menagement_api.enums.JobPositions;
import com.Okina021.employee_menagement_api.models.Employee;
import com.Okina021.employee_menagement_api.validation.CpfCnpj;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeUpdateDto(
        @Size(min = 3, max = 255)
        String fullName,
        @Size(min = 11, max = 14)
        @CpfCnpj
        String document,
        @Past
        LocalDate birthDate,
        @Email
        String email,
        String phoneNumber,
        JobPositions position,
        BigDecimal salary,
        AddressRequestDto address
) {
    public static Employee toEntity(EmployeeUpdateDto dto) {
        return Employee.builder()
                .fullName(dto.fullName())
                .document(dto.document())
                .birthDate(dto.birthDate())
                .email(dto.email())
                .phoneNumber(dto.phoneNumber())
                .position(dto.position())
                .salary(dto.salary())
                .address(AddressRequestDto.toEntity(dto.address()))
                .build();
    }
}
