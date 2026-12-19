package com.example.jpamappings.JPA_Mappings.controller;

import com.example.jpamappings.JPA_Mappings.entity.EmployeeEntity;
import com.example.jpamappings.JPA_Mappings.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/{employeeId}")
    public EmployeeEntity getEmployeeById(@PathVariable Long employeeId) {
        return employeeService.getEmployee(employeeId);
    }

    @PostMapping
    public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity employee) {
        return employeeService.createNewEmployee(employee);
    }
}
