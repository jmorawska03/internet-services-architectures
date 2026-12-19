package org.example.demo;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final RestTemplate restTemplate;
    private final String EMPLOYEE_BASE_URL = "http://employee-service/events/departments";

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository, RestTemplate restTemplate) {
        this.departmentRepository = departmentRepository;
        this.restTemplate = restTemplate;
    }

    @Transactional
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    @Transactional
    Optional<Department> findById(UUID id) {
        return departmentRepository.findById(id);
    }

    @Transactional
    public Department save(Department department) {
        Department savedDepartment = departmentRepository.save(department);
        try {
            record EventDto(UUID id, String name) {}
            restTemplate.put(EMPLOYEE_BASE_URL + "/{id}", new EventDto(savedDepartment.getId(), savedDepartment.getName()), savedDepartment.getId());
        }
        catch(Exception e) {
            System.err.println("Błąd komunikacji z employee-service: " + e.getMessage());
        }
        return savedDepartment;
    }

    @Transactional
    public void deleteById(UUID id) {
        departmentRepository.deleteById(id);
        try{
            restTemplate.delete(EMPLOYEE_BASE_URL + "/{id}", id);
        }
        catch(Exception e) {
            System.err.println("Błąd komunikacji z employee-service: " + e.getMessage());
        }
    }
}
