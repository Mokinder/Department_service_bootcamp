package com.mokinder.department_service.service;

import com.mokinder.department_service.model.Department;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface DepartmentService {
    public Department creatDepartment(Department department);
    public Optional<Department> getById(Long id);
    public List<Department> getAllDepartments();
}
