package com.example.jpamappings.JPA_Mappings.controller;

import com.example.jpamappings.JPA_Mappings.entity.DepartmentEntity;
import com.example.jpamappings.JPA_Mappings.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/department")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @GetMapping("/{departmentId}")
    public DepartmentEntity getDepartmentById(@PathVariable Long departmentId) {
        return departmentService.getDepartment(departmentId);
    }

    @PostMapping
    public DepartmentEntity createNewDepartment(@RequestBody DepartmentEntity department) {
        return departmentService.createNewDepartment(department);
    }
}
