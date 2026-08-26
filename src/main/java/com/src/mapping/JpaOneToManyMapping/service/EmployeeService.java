package com.src.mapping.JpaOneToManyMapping.service;

import com.src.mapping.JpaOneToManyMapping.model.Department;
import com.src.mapping.JpaOneToManyMapping.model.Employee;
import com.src.mapping.JpaOneToManyMapping.repo.DepartmentRepository;
import com.src.mapping.JpaOneToManyMapping.repo.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional
    public void addEmployeeByDeptName(String name, Employee e) {
        Department d = departmentRepository.findByName(name);
        if(d != null) {
            d.addEmployee(e);
            departmentRepository.save(d);
        } else {
            Department d1 = new Department();
            d1.setName(name);
            d1.addEmployee(e);
            departmentRepository.save(d1);
        }
    }

    public List<Employee> getEmployees() {
        return employeeRepository.findAllByOrderByIdDesc();
    }
}
