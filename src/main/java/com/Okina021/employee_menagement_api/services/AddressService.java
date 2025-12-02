package com.Okina021.employee_menagement_api.services;

import com.Okina021.employee_menagement_api.dtos.AddressRequestDto;
import com.Okina021.employee_menagement_api.dtos.AddressResponseDto;
import com.Okina021.employee_menagement_api.models.Address;
import com.Okina021.employee_menagement_api.repositories.AddressRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;

    @Transactional
    public AddressResponseDto save(AddressRequestDto dto) {
        return AddressResponseDto.fromEntity(addressRepository.save(AddressRequestDto.toEntity(dto)));
    }

    @Transactional(readOnly = true)
    public AddressResponseDto findById(UUID id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Address not found"));
        return AddressResponseDto.fromEntity(address);
    }

    @Transactional(readOnly = true)
    public Page<AddressResponseDto> findAll(Pageable pageable) {
        return addressRepository.findAll(pageable)
                .map(AddressResponseDto::fromEntity);
    }

    @Transactional(readOnly = true)
    public Page<AddressResponseDto> findByCity(String city, Pageable pageable) {
        return addressRepository.findByCity(city, pageable)
                .map(AddressResponseDto::fromEntity);
    }

    @Transactional(readOnly = true)
    public Page<AddressResponseDto> findByCountry(String country, Pageable pageable) {
        return addressRepository.findByCountry(country, pageable)
                .map(AddressResponseDto::fromEntity);
    }

    @Transactional
    public AddressResponseDto update(UUID id, AddressRequestDto dto) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Address not found"));

        Optional.ofNullable(dto.street())
                .ifPresent(address::setStreet);

        Optional.ofNullable(dto.number())
                .ifPresent(address::setNumber);

        Optional.ofNullable(dto.complement())
                .ifPresent(address::setComplement);

        Optional.ofNullable(dto.city())
                .ifPresent(address::setCity);

        Optional.ofNullable(dto.state())
                .ifPresent(address::setState);

        Optional.ofNullable(dto.country())
                .ifPresent(address::setCountry);

        Optional.ofNullable(dto.zipCode())
                .ifPresent(address::setZipCode);

        return AddressResponseDto.fromEntity(addressRepository.save(address));
    }

    public void delete(UUID id) {
        var toDelete  = addressRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Address not found"));
        addressRepository.delete(toDelete);
    }
}