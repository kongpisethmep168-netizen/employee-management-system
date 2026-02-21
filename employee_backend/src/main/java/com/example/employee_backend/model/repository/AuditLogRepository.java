package com.example.ems.audit;

import com.example.ems.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    /**
     * Find all audit logs for a specific entity name
     * @param entityName the name of the entity (e.g., "Employee", "Department")
     * @return list of matching AuditLog records
     */
    List<AuditLog> findByEntityName(String entityName);
}