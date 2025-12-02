package com.Okina021.employee_menagement_api.services;

import com.Okina021.employee_menagement_api.dtos.EmployeeRequestDto;
import com.Okina021.employee_menagement_api.dtos.EmployeeResponseDto;
import com.Okina021.employee_menagement_api.dtos.EmployeeUpdateDto;
import com.Okina021.employee_menagement_api.models.Employee;
import com.Okina021.employee_menagement_api.repositories.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public Page<EmployeeResponseDto> findAll(org.springframework.data.domain.Pageable pageable){
        return employeeRepository.findAll(pageable).map(EmployeeResponseDto::fromEntity);
    }

    public Page<EmployeeResponseDto> findByFullName(String fullName, Pageable pageable){
        return employeeRepository.findByFullNameContainingIgnoreCase(fullName, pageable).map(EmployeeResponseDto::fromEntity);
    }

    public EmployeeResponseDto findById(UUID uuid){
        return EmployeeResponseDto.fromEntity(employeeRepository.findById(uuid).orElseThrow(() -> new EntityNotFoundException("Employee not found")));
    }

    public EmployeeResponseDto findByDocument(String document){
        return EmployeeResponseDto.fromEntity(employeeRepository.findByDocument(document).orElseThrow(() -> new EntityNotFoundException("Employee not found")));
    }

    public EmployeeResponseDto findByEmail(String email){
        return EmployeeResponseDto.fromEntity(employeeRepository.findByEmail(email).orElseThrow(() -> new EntityNotFoundException("Employee not found")));
    }

    public EmployeeResponseDto save(EmployeeRequestDto dto){
        return EmployeeResponseDto.fromEntity(employeeRepository.save(EmployeeRequestDto.toEntity(dto)));
    }

    public List<EmployeeResponseDto> saveAll(List<EmployeeRequestDto> dtos){
        List<Employee> employeeList = dtos.stream().map(EmployeeRequestDto::toEntity).toList();
        return employeeRepository.saveAll(employeeList).stream().map(EmployeeResponseDto::fromEntity).toList();
    }

    public void delete(UUID uuid){
        var toDelete  = employeeRepository.findById(uuid).orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        employeeRepository.delete(toDelete);
    }

    public EmployeeResponseDto update(UUID uuid, EmployeeUpdateDto dto){
        var employee = employeeRepository.findById(uuid).orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        Optional.ofNullable(dto.fullName()).ifPresent(employee::setFullName);
        Optional.ofNullable(dto.document()).ifPresent(employee::setDocument);
        Optional.ofNullable(dto.birthDate()).ifPresent(employee::setBirthDate);
        Optional.ofNullable(dto.email()).ifPresent(employee::setEmail);
        Optional.ofNullable(dto.phoneNumber()).ifPresent(employee::setPhoneNumber);
        Optional.ofNullable(dto.position()).ifPresent(employee::setPosition);
        Optional.ofNullable(dto.address()).ifPresent(
                address -> employee.setAddress(EmployeeUpdateDto.toEntity(dto).getAddress())
        );
        return EmployeeResponseDto.fromEntity(employeeRepository.save(employee));
    }
}
