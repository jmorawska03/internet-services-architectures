package org.example.demo.dto;

import java.util.List;
import java.util.UUID;

public record DepartmentDto(UUID id, String name, int floor) {
}
