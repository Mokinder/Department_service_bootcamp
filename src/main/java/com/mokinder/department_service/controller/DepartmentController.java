package com.mokinder.department_service.controller;

import com.mokinder.department_service.model.Department;
import com.mokinder.department_service.service.DepartmentServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);

    @Autowired
    DepartmentServiceImpl departmentService;

    @PostMapping("/add")
    public Department addDepartment(@RequestBody Department department){
        return departmentService.creatDepartment(department);
    }

    @GetMapping("/list-all-departments")
    public List<Department> getAllDepartments(){
        return departmentService.getAllDepartments();
    }

    @GetMapping("/fetch/{id}")
    public Optional<Department> getById(@PathVariable Long id){
        return departmentService.getById(id);
    }

    @GetMapping("/with-employees")
    public List<Department> findAllWithEmployee(){
        return departmentService.findEmployeeswithDept();
    }



}
