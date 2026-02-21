package com.example.ems.mapper;

import com.example.ems.dto.DepartmentRequest;
import com.example.ems.dto.DepartmentResponse;
import com.example.ems.model.Department;

public class DepartmentMapper {

    /**
     * Convert DepartmentRequest DTO to Department entity
     */
    public static Department toEntity(DepartmentRequest request) {
        if (request == null) {
            return null;
        }

        return Department.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
    }

    /**
     * Convert Department entity to DepartmentResponse DTO
     */
    public static DepartmentResponse toDto(Department department) {
        if (department == null) {
            return null;
        }

        return DepartmentResponse.builder()
                .id(department.getId())
                .name(department.getName())
                .description(department.getDescription())
                .build();
    }
}