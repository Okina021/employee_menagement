package com.Okina021.employee_menagement_api.repositories;

import com.Okina021.employee_menagement_api.models.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    Optional<Employee> findByDocument(String document);
    Optional<Employee> findByEmail(String email);
    Page<Employee> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);

}
