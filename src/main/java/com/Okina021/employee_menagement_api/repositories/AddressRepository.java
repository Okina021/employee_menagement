package com.Okina021.employee_menagement_api.repositories;

import com.Okina021.employee_menagement_api.models.Address;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AddressRepository extends JpaRepository <Address, UUID> {
    Page<Address> findByCity(String city, Pageable pageable);
    Page<Address> findByCountry(String country, Pageable pageable);
}
