package com.example.ems.mapper;

import com.example.ems.dto.PositionRequest;
import com.example.ems.dto.PositionResponse;
import com.example.ems.model.Position;

public class PositionMapper {

    /**
     * Convert PositionRequest DTO to Position entity
     */
    public static Position toEntity(PositionRequest request) {
        if (request == null) {
            return null;
        }

        return Position.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .build();
    }

    /**
     * Convert Position entity to PositionResponse DTO
     */
    public static PositionResponse toDto(Position position) {
        if (position == null) {
            return null;
        }

        return PositionResponse.builder()
                .id(position.getId())
                .title(position.getTitle())
                .description(position.getDescription())
                .build();
    }
}