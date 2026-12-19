package org.example.demo.department;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Entity
//Nazwy tabel i moolumn takie same jak w Department (bo to tak naprawde ta sama tabela)
@Table(name = "departments")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SimplifiedDepartment implements Comparable<SimplifiedDepartment>, Serializable {
    @Id
    @Column(name = "id")
    private UUID id;
    @Column(name = "name")
    private String name;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SimplifiedDepartment that = (SimplifiedDepartment) o;
        return Objects.equals(this.id, that.id);
    }

    @Override
    public int compareTo(SimplifiedDepartment o) {
        return this.id.compareTo(o.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "SimplifiedDepartment{id = " + id + ", name = " + name + "}";
    }
}
