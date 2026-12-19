package com.example.jpamappings.JPA_Mappings.service;

import com.example.jpamappings.JPA_Mappings.entity.DepartmentEntity;
import com.example.jpamappings.JPA_Mappings.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private DepartmentRepository departmentRepository;


    public DepartmentEntity createNewDepartment(DepartmentEntity department) {
        return departmentRepository.save(department);
    }

    public DepartmentEntity getDepartment(Long departmentId) {
        return departmentRepository.findById(departmentId).orElseThrow();
    }

    public List<DepartmentEntity> findAllDepartments() {
        return departmentRepository.findAll();
    }
}
