package com.practicetask.demo.service;

import com.practicetask.demo.model.Employee;

import java.util.List;

public interface EmployeeServiceInterface {
    //methods
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployee();
    Employee getEmployeeById(Long id);
    void deleteEmployee(Long id);

}
