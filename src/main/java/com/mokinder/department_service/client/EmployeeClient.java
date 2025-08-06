package com.mokinder.department_service.client;

import com.mokinder.department_service.model.EmployeeEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange
public interface EmployeeClient {

    @GetExchange("/employee/get-by-dept/{departmentId}")
    public List<EmployeeEntity> getEmployeeByDepartment(@PathVariable ("departmentId")Long departmentId);

}
