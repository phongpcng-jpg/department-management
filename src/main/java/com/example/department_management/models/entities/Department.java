package com.example.department_management.models.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "departments")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 50)
    private String name;

    @Column(length = 100)
    private String description;

    @OneToMany(mappedBy = "department")
    @ToString.Exclude
    @Builder.Default
    private List<Employee> employees = new ArrayList<>();

}
