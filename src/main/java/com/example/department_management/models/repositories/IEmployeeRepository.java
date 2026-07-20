package com.example.department_management.models.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.department_management.models.entities.Employee;

public interface IEmployeeRepository
        extends JpaRepository<Employee,Long> {

    boolean existsByEmail(String email);

}
