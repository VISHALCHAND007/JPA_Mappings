package com.example.jpamappings.JPA_Mappings.repository;

import com.example.jpamappings.JPA_Mappings.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}