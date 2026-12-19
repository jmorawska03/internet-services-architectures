package org.example.demo;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.example.demo.department.SimplifiedDepartment;
import org.example.demo.department.SimplifiedDepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final SimplifiedDepartmentRepository simplifiedDepartmentRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository,  SimplifiedDepartmentRepository simplifiedDepartmentRepository) {
        this.employeeRepository = employeeRepository;
        this.simplifiedDepartmentRepository = simplifiedDepartmentRepository;
    }

    @Transactional
    public List<Employee> findAll(){
        return employeeRepository.findAll();
    }

    @Transactional
    public List<SimplifiedDepartment> findAllDepartments(){
        return simplifiedDepartmentRepository.findAll();
    }

    @Transactional
    public Optional<Employee> findById(UUID id){
        return employeeRepository.findById(id);
    }

    @Transactional
    public Optional<SimplifiedDepartment> findSimplifiedDepartmentById(UUID id){
        return simplifiedDepartmentRepository.findById(id);
    }

    @Transactional
    public List<Employee> findBySimplifiedDepartment(SimplifiedDepartment simplifiedDepartment){
        return employeeRepository.findBySimplifiedDepartment(simplifiedDepartment);
    }

    @Transactional
    public Employee save(Employee employee){
        return employeeRepository.save(employee);
    }

    @Transactional
    public void saveSimplifiedDepartment(SimplifiedDepartment simplifiedDepartment){
        simplifiedDepartmentRepository.save(simplifiedDepartment);
    }

    @Transactional
    public void deleteById(UUID id){
        employeeRepository.deleteById(id);
    }

    @Transactional
    public void deleteBySimplifiedDepartment(UUID id){
        simplifiedDepartmentRepository.deleteById(id);
    }



}
