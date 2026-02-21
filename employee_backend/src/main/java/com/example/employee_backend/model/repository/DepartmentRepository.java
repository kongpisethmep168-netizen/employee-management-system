package com.example.ems.repository;

import com.example.employee_backend.model.repository.Department;
import com.example.ems.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /**
     * Optional: find a department by its name
     */
    Department findByName(String name);
}