package com.example.jpamappings.JPA_Mappings.repository;

import com.example.jpamappings.JPA_Mappings.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
}