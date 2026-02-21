package com.example.ems.specification;

import com.example.ems.model.Employee;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeSpecification {

    public static Specification<Employee> filterEmployees(
            Long departmentId,
            Long positionId,
            String employeeName,
            LocalDate startDate,
            LocalDate endDate
    ) {
        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            // Filter by Department
            if (departmentId != null) {
                Join<Object, Object> departmentJoin = root.join("department");
                predicates.add(criteriaBuilder.equal(departmentJoin.get("id"), departmentId));
            }

            // Filter by Position
            if (positionId != null) {
                Join<Object, Object> positionJoin = root.join("position");
                predicates.add(criteriaBuilder.equal(positionJoin.get("id"), positionId));
            }

            // Filter by Employee Name (firstName or lastName)
            if (employeeName != null && !employeeName.isEmpty()) {
                Predicate firstNamePredicate = criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("firstName")),
                        "%" + employeeName.toLowerCase() + "%"
                );

                Predicate lastNamePredicate = criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("lastName")),
                        "%" + employeeName.toLowerCase() + "%"
                );

                predicates.add(criteriaBuilder.or(firstNamePredicate, lastNamePredicate));
            }

            // Filter by date range (if you have createdAt field)
            if (startDate != null && endDate != null) {
                predicates.add(criteriaBuilder.between(
                        root.get("createdAt"),
                        startDate.atStartOfDay(),
                        endDate.atTime(23, 59, 59)
                ));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}