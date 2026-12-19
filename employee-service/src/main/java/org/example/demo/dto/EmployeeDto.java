package org.example.demo.dto;

import org.example.demo.department.SimplifiedDepartment;

import java.util.UUID;

public record EmployeeDto(UUID id, String name, String surname, Double salary, SimplifiedDepartment simplifiedDepartment) {
}
