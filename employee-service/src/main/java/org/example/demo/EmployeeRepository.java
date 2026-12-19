package org.example.demo;

import org.example.demo.department.SimplifiedDepartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
    List<Employee> findBySimplifiedDepartment(SimplifiedDepartment simplifiedDepartment);
}
