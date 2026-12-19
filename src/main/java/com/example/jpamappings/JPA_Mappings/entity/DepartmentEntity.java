package com.example.jpamappings.JPA_Mappings.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Table(name = "department")
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dept_manager")
    private EmployeeEntity manager;
}
