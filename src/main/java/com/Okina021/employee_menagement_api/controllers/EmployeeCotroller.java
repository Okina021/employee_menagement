package com.Okina021.employee_menagement_api.controllers;

import com.Okina021.employee_menagement_api.dtos.EmployeeRequestDto;
import com.Okina021.employee_menagement_api.dtos.EmployeeResponseDto;
import com.Okina021.employee_menagement_api.dtos.EmployeeUpdateDto;
import com.Okina021.employee_menagement_api.services.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employees")
public class EmployeeCotroller {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<Page<EmployeeResponseDto>> findAll(Pageable pageable){
        return ResponseEntity.ok(employeeService.findAll(pageable));
    }

    @PostMapping("/books")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<List<EmployeeResponseDto>> saveAll(@RequestBody @Valid List<EmployeeRequestDto> dtos){
        return ResponseEntity.ok(employeeService.saveAll(dtos));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<EmployeeResponseDto> save(@RequestBody @Valid EmployeeRequestDto dto){
        return ResponseEntity.ok(employeeService.save(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> findById(@PathVariable UUID id){
        return ResponseEntity.ok(employeeService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id){
        employeeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> update(@PathVariable UUID id, @RequestBody EmployeeUpdateDto dto){
        return ResponseEntity.ok(employeeService.update(id, dto));
    }
}
