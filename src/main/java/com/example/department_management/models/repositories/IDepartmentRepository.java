package com.example.department_management.models.repositories;

import com.example.department_management.models.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDepartmentRepository extends JpaRepository<Department,Long> {
}