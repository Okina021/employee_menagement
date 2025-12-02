package com.Okina021.employee_menagement_api.controllers;

import com.Okina021.employee_menagement_api.dtos.AddressResponseDto;
import com.Okina021.employee_menagement_api.services.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @GetMapping("/{id}")
    public ResponseEntity<AddressResponseDto> findById(@PathVariable UUID id) {
        AddressResponseDto response = addressService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<AddressResponseDto>> findAll(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<AddressResponseDto> response = addressService.findAll(pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<Page<AddressResponseDto>> findByCity(
            @PathVariable String city,
            @PageableDefault(size = 10, sort = "city") Pageable pageable) {
        Page<AddressResponseDto> response = addressService.findByCity(city, pageable);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/country/{country}")
    public ResponseEntity<Page<AddressResponseDto>> findByCountry(
            @PathVariable String country,
            @PageableDefault(size = 10, sort = "country") Pageable pageable) {
        Page<AddressResponseDto> response = addressService.findByCountry(country, pageable);
        return ResponseEntity.ok(response);
    }

}