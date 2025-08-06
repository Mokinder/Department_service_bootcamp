package com.mokinder.department_service.service;

import com.mokinder.department_service.client.EmployeeClient;
import com.mokinder.department_service.model.Department;
import com.mokinder.department_service.model.EmployeeEntity;
import com.mokinder.department_service.repository.DepartmentRepository;
import com.mokinder.department_service.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements DepartmentService{

    @Autowired
    DepartmentRepository departmentRepository;

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    EmployeeClient employeeClient;

    @Override
    public Department creatDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Optional<Department> getById(Long id) {
        return departmentRepository.findById(id);
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public List<Department> findEmployeeswithDept() {
        List<EmployeeEntity> departments = employeeRepository.findAll();
        departments.forEach(department -> department.setDepartment((Department) employeeClient.getEmployeeByDepartment(department.getId())));
        return employeeRepository.findEmployeesByDepartmentId(departments);
    }
}
