package org.example.demo.department;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SimplifiedDepartmentRepository extends JpaRepository<SimplifiedDepartment, UUID> {
}
