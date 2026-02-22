package com.example.ems.service.impl;

import com.example.ems.dto.request.DepartmentRequest;
import com.example.ems.dto.response.DepartmentResponse;
import com.example.ems.entity.Department;
import com.example.ems.exception.ResourceNotFoundException;
import com.example.ems.mapper.DepartmentMapper;
import com.example.ems.repository.DepartmentRepository;
import com.example.ems.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponse create(DepartmentRequest request) {

        if (departmentRepository.existsByName(request.getName())) {
            throw new RuntimeException("Department already exists");
        }

        Department department = departmentMapper.toEntity(request);

        return departmentMapper.toResponse(
                departmentRepository.save(department)
        );
    }

    @Override
    public DepartmentResponse update(Long id, DepartmentRequest request) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        departmentMapper.updateEntityFromRequest(request, department);

        return departmentMapper.toResponse(
                departmentRepository.save(department)
        );
    }

    @Override
    public DepartmentResponse getById(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        return departmentMapper.toResponse(department);
    }

    @Override
    public Page<DepartmentResponse> getAll(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        return departmentRepository.findAll(pageable)
                .map(departmentMapper::toResponse);
    }

    @Override
    public void delete(Long id) {

        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        departmentRepository.delete(department);
    }
}