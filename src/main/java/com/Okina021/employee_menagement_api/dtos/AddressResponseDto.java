package com.Okina021.employee_menagement_api.dtos;

import com.Okina021.employee_menagement_api.enums.StateBr;
import com.Okina021.employee_menagement_api.models.Address;
import com.Okina021.employee_menagement_api.models.Employee;

import java.time.LocalDateTime;
import java.util.UUID;

public record AddressResponseDto(
        UUID id,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String street,
        String number,
        String complement,
        String city,
        StateBr stateBR,
        String country,
        String zipCode
) {
    public static AddressResponseDto fromEntity(Address address) {
        return new AddressResponseDto(
                address.getId(),
                address.getCreatedAt(),
                address.getUpdatedAt(),
                address.getStreet(),
                address.getNumber(),
                address.getComplement(),
                address.getCity(),
                address.getState(),
                address.getCountry(),
                address.getZipCode()
        );
    }
}
