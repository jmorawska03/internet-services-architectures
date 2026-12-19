package org.example.demo;

import org.example.demo.dto.DepartmentCreateUpdateDto;
import org.example.demo.dto.DepartmentDto;
import org.example.demo.dto.DepartmentReadListDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RequestMapping("/api/departments")
@RestController
public class DepartmentController {
    private final DepartmentService departmentService;
    @Autowired
    public DepartmentController(DepartmentService departmentService){
        this.departmentService = departmentService;
    }

    @GetMapping
    public List<DepartmentReadListDto> findAllDepartments(){
        return departmentService.findAll().stream().map(d-> new DepartmentReadListDto(d.getId(), d.getName(), d.getFloor())).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public DepartmentDto findDepartmentById(@PathVariable UUID id){
        return departmentService.findById(id).map(d-> new DepartmentDto(d.getId(), d.getName(), d.getFloor())).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found with ID: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DepartmentDto createDepartment(@RequestBody DepartmentCreateUpdateDto departmentCreateUpdateDto){
        Department newDepartment = Department.builder().id(UUID.randomUUID()).name(departmentCreateUpdateDto.name()).floor(departmentCreateUpdateDto.floor()).build();
        departmentService.save(newDepartment);
        return new DepartmentDto(newDepartment.getId(), newDepartment.getName(), newDepartment.getFloor());
    }

    @PutMapping("/{id}")
    public DepartmentDto updateDepartment(@PathVariable UUID id, @RequestBody DepartmentCreateUpdateDto departmentCreateUpdateDto){
        Department existingDepartment = departmentService.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found with ID: " + id));
        existingDepartment.setName(departmentCreateUpdateDto.name());
        existingDepartment.setFloor(departmentCreateUpdateDto.floor());
        departmentService.save(existingDepartment);
        return new DepartmentDto(id, existingDepartment.getName(), existingDepartment.getFloor());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDepartment(@PathVariable UUID id){
        if (!departmentService.findById(id).isPresent()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found");
        }
        departmentService.deleteById(id);
    }
}
