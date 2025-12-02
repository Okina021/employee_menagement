package com.Okina021.employee_menagement_api.dtos;

import com.Okina021.employee_menagement_api.enums.StateBr;
import com.Okina021.employee_menagement_api.models.Address;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AddressRequestDto(
        @NotBlank
        String street,

        String number,

        String complement,

        @NotBlank
        String city,

        @NotBlank
        StateBr state,

        @NotBlank
        String country,

        @NotBlank
        @Size(min = 8, max = 8)
        String zipCode
) {
    public static Address toEntity(AddressRequestDto dto){
        return Address.builder()
                .street(dto.street())
                .number(dto.number())
                .complement(dto.complement())
                .city(dto.city())
                .state(dto.state())
                .country(dto.country())
                .zipCode(dto.zipCode())
                .build();
    }
}
