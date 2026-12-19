package org.example.demo;

import jakarta.persistence.*;
import lombok.*;
import org.example.demo.department.SimplifiedDepartment;
import org.example.demo.department.SimplifiedDepartmentDto;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "employees")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee implements Comparable<Employee>, Serializable {
    @Id
    @Column(name = "id")
    private UUID id;
    @Column(name = "name")
    private String name;
    @Column(name = "surname")
    private String surname;
    @Column(name = "salary")
    private double salary;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simplified_department_id")
    private SimplifiedDepartment simplifiedDepartment;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee that = (Employee) o;
        return Objects.equals(this.id, that.id);
    }

    @Override
    public int compareTo(Employee o) {
        return this.id.compareTo(o.id);
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.id);
    }

    @Override
    public String toString() {
        return "Employee{id = " + id +", name = " + name + ", surname = " + surname + ", salary = " + salary + ", departmentId = " + simplifiedDepartment.getId() + "}";
    }
}

