package com.example.ems.service.impl;

import com.example.employee_backend.model.service.impl.PositionService;
import com.example.ems.dto.PositionRequest;
import com.example.ems.dto.PositionResponse;
import com.example.ems.exception.ResourceNotFoundException;
import com.example.ems.mapper.PositionMapper;
import com.example.ems.model.Position;
import com.example.ems.repository.PositionRepository;
import com.example.ems.service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PositionServiceImpl implements PositionService {

    private final PositionRepository positionRepository;

    @Override
    public PositionResponse createPosition(PositionRequest request) {
        Position position = PositionMapper.toEntity(request);
        Position saved = positionRepository.save(position);
        return PositionMapper.toDto(saved);
    }

    @Override
    public PositionResponse getPositionById(Long id) {
        Position position = positionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Position not found with id: " + id));
        return PositionMapper.toDto(position);
    }

    @Override
    public List<PositionResponse> getAllPositions() {
        return positionRepository.findAll()
                .stream()
                .map(PositionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PositionResponse updatePosition(Long id, PositionRequest request) {
        Position position = positionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Position not found with id: " + id));

        position.setTitle(request.getTitle());
        position.setDescription(request.getDescription());

        Position updated = positionRepository.save(position);
        return PositionMapper.toDto(updated);
    }

    @Override
    public void deletePosition(Long id) {
        Position position = positionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Position not found with id: " + id));
        positionRepository.delete(position);
    }
}