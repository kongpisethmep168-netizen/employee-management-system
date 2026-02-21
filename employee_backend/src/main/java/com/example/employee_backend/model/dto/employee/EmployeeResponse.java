package com.example.ems.dto;

import com.example.employee_backend.model.dto.position.PositionResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private com.example.ems.dto.DepartmentResponse department;

    private PositionResponse position;
}