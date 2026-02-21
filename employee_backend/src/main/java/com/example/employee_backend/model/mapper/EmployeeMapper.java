package com.example.ems.mapper;

import com.example.ems.dto.DepartmentResponse;
import com.example.ems.dto.EmployeeRequest;
import com.example.ems.dto.EmployeeResponse;
import com.example.ems.dto.PositionResponse;
import com.example.ems.model.Department;
import com.example.ems.model.Employee;
import com.example.ems.model.Position;

public class EmployeeMapper {

    /**
     * Convert EmployeeRequest DTO to Employee entity
     */
    public static Employee toEntity(EmployeeRequest request, Department department, Position position) {
        if (request == null) {
            return null;
        }

        return Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .department(department)
                .position(position)
                .build();
    }

    /**
     * Convert Employee entity to EmployeeResponse DTO
     */
    public static EmployeeResponse toDto(Employee employee) {
        if (employee == null) {
            return null;
        }

        DepartmentResponse deptDto = DepartmentResponse.builder()
                .id(employee.getDepartment().getId())
                .name(employee.getDepartment().getName())
                .description(employee.getDepartment().getDescription())
                .build();

        PositionResponse posDto = PositionResponse.builder()
                .id(employee.getPosition().getId())
                .title(employee.getPosition().getTitle())
                .description(employee.getPosition().getDescription())
                .build();

        return EmployeeResponse.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .phone(employee.getPhone())
                .department(deptDto)
                .position(posDto)
                .build();
    }
}