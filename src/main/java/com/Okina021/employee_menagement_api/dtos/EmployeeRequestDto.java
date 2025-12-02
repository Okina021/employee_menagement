package com.Okina021.employee_menagement_api.dtos;

import com.Okina021.employee_menagement_api.enums.JobPositions;
import com.Okina021.employee_menagement_api.models.Employee;
import com.Okina021.employee_menagement_api.validation.CpfCnpj;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeRequestDto(
        @NotBlank
        @Size(min = 3, max = 255)
        String fullName,

        @NotBlank
        @CpfCnpj
        @Size(min = 11, max = 14)
        String document,

        @Past
        LocalDate birthDate,

        @NotBlank
        @Email
        String email,

        @NotBlank
        String phoneNumber,

        @NotNull
        JobPositions position,

        @PositiveOrZero
        @NotNull
        BigDecimal salary,

        @NotNull
        AddressRequestDto address
) {
    public static Employee toEntity(EmployeeRequestDto dto) {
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
