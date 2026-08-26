package com.src.mapping.JpaOneToManyMapping.service;

import com.src.mapping.JpaOneToManyMapping.model.Department;
import com.src.mapping.JpaOneToManyMapping.repo.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public Department addDepartment(String name) {
        Department d = new Department();
        d.setName(name);
        Department savedDepartment = departmentRepository.save(d);
        return savedDepartment;
    }
}
