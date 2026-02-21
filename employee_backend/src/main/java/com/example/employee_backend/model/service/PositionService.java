package com.example.ems.service;

import com.example.ems.dto.PositionRequest;
import com.example.ems.dto.PositionResponse;

import java.util.List;

public interface PositionService {

    PositionResponse createPosition(PositionRequest request);

    PositionResponse getPositionById(Long id);

    List<PositionResponse> getAllPositions();

    PositionResponse updatePosition(Long id, PositionRequest request);

    void deletePosition(Long id);
}