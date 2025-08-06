package com.mokinder.department_service.repository;

import com.mokinder.department_service.model.Department;
import com.mokinder.department_service.model.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {

    List<Department> findEmployeesByDepartmentId(@Param("departmentId") List<EmployeeEntity> departmentId);}
