package com.src.mapping.JpaOneToManyMapping.repo;

import com.src.mapping.JpaOneToManyMapping.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    Department findByName(String name);
}
