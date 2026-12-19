package com.example.jpamappings.JPA_Mappings.service;

import com.example.jpamappings.JPA_Mappings.entity.EmployeeEntity;
import com.example.jpamappings.JPA_Mappings.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeEntity createNewEmployee(EmployeeEntity employee) {
        return employeeRepository.save(employee);
    }

    public EmployeeEntity getEmployee(Long employeeID) {
        return employeeRepository.findById(employeeID).orElseThrow();
    }

    public List<EmployeeEntity> findAllEmployees() {
        return employeeRepository.findAll();
    }
}
