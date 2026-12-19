package org.example.demo.dto;

import java.util.UUID;

public record EmployeeReadListDto(UUID id, String name, String surname, Double salary) {
}
