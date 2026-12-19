package org.example.demo;

import org.example.demo.department.SimplifiedDepartment;
import org.example.demo.department.SimplifiedDepartmentCreateUpdateDto;
import org.example.demo.dto.EmployeeCreateUpdateDto;
import org.example.demo.dto.EmployeeDto;
import org.example.demo.dto.EmployeeReadListDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;


@RestController
public class EmployeeController {
    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/api/employees")
    public List<EmployeeReadListDto> findAll() {
        return employeeService.findAll().stream().map(e-> new EmployeeReadListDto(e.getId(), e.getName(), e.getSurname(), e.getSalary())).collect(Collectors.toList());
    }

    @GetMapping("/api/departments/{departmentId}/employees")
    public List<EmployeeReadListDto> findByDepartmentId(@PathVariable UUID departmentId) {
        SimplifiedDepartment existingDepartment = employeeService.findSimplifiedDepartmentById(departmentId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found with ID: " + departmentId));
        return employeeService.findBySimplifiedDepartment(existingDepartment).stream().map(e -> new EmployeeReadListDto(e.getId(), e.getName(), e.getSurname(), e.getSalary())).collect(Collectors.toList());
    }

    @GetMapping("/api/employees/{id}")
    public EmployeeDto findById(@PathVariable UUID id) {
        return employeeService.findById(id).map(e-> new EmployeeDto(e.getId(), e.getName(), e.getSurname(), e.getSalary(),  e.getSimplifiedDepartment())).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with ID: " + id));
    }

    @PostMapping("/api/departments/{departmentId}/employees")
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeDto createEmployee(@PathVariable UUID departmentId, @RequestBody EmployeeCreateUpdateDto employeeCreateUpdateDto) {
        Employee newEmployee = Employee.builder().id(UUID.randomUUID()).name(employeeCreateUpdateDto.name()).surname(employeeCreateUpdateDto.surname()).salary(employeeCreateUpdateDto.salary()).build();
        SimplifiedDepartment existingDepartment = employeeService.findSimplifiedDepartmentById(departmentId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found with ID: " + departmentId));
        newEmployee.setSimplifiedDepartment(existingDepartment);
        employeeService.save(newEmployee);
        return new EmployeeDto(newEmployee.getId(), newEmployee.getName(),  newEmployee.getSurname(), newEmployee.getSalary(), newEmployee.getSimplifiedDepartment());
    }

    @PutMapping("events/departments/{idDepartment}")
    public void updateSimplifiedDepartment(@PathVariable UUID idDepartment, @RequestBody SimplifiedDepartmentCreateUpdateDto simplifiedDepartmentCreateUpdateDto) {
        SimplifiedDepartment newSimplifiedDepartment = SimplifiedDepartment.builder().id(idDepartment).name(simplifiedDepartmentCreateUpdateDto.name()).build();
        SimplifiedDepartment existingDepartment = employeeService.findSimplifiedDepartmentById(idDepartment).orElse(new SimplifiedDepartment());
        existingDepartment.setName(newSimplifiedDepartment.getName());
        employeeService.saveSimplifiedDepartment(newSimplifiedDepartment);
    }

    @PutMapping("/api/departments/{departmentId}/employees/{idEmployee}")
    public EmployeeDto updateEmployee(@PathVariable UUID departmentId, @PathVariable UUID idEmployee, @RequestBody EmployeeCreateUpdateDto employeeCreateUpdateDto) {
        SimplifiedDepartment existingDepartment = employeeService.findSimplifiedDepartmentById(departmentId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found with ID: " + departmentId));
        Employee existingEmployee = employeeService.findById(idEmployee).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with ID: " + idEmployee));
        existingEmployee.setName(employeeCreateUpdateDto.name());
        existingEmployee.setSurname(employeeCreateUpdateDto.surname());
        existingEmployee.setSalary(employeeCreateUpdateDto.salary());
        existingEmployee.setSimplifiedDepartment(existingDepartment);
        employeeService.save(existingEmployee);
        return new EmployeeDto(existingEmployee.getId(), existingEmployee.getName(), existingEmployee.getSurname(), existingEmployee.getSalary(), existingEmployee.getSimplifiedDepartment());
    }

    @DeleteMapping("/api/employees/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(@PathVariable UUID id) {
        if(!employeeService.findById(id).isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found");
        }
        employeeService.deleteById(id);
    }

    @DeleteMapping("/events/departments/{idDepartment}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSimplifiedDepartment(@PathVariable UUID idDepartment) {
        SimplifiedDepartment existingDepartment = employeeService.findSimplifiedDepartmentById(idDepartment).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "SimplifiedDepartment not found"));
        List<Employee> existingEmployees = employeeService.findBySimplifiedDepartment(existingDepartment);
        existingEmployees.forEach(e -> employeeService.deleteById(e.getId()));
        employeeService.deleteBySimplifiedDepartment(idDepartment);
    }
}
