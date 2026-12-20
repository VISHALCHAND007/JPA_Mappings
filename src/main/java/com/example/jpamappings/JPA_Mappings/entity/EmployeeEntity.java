package com.example.jpamappings.JPA_Mappings.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Table(name = "employee")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @OneToOne(mappedBy = "manager")
    private DepartmentEntity department;

    @ManyToOne
    @JoinColumn(name = "worker_dept_id")
    private DepartmentEntity workerOfDepartment;
}
