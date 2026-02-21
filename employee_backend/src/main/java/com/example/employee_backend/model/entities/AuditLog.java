package com.example.ems.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "action", nullable = false)
    private String action; // e.g., CREATE, UPDATE, DELETE

    @Column(name = "entity_name", nullable = false)
    private String entityName; // e.g., Employee, Department

    @Column(name = "entity_id")
    private Long entityId; // ID of the affected entity

    @Column(name = "performed_by", nullable = false)
    private String performedBy; // username who performed the action

    @Column(name = "performed_at", nullable = false)
    private LocalDateTime performedAt; // timestamp of the action
}