package com.practicetask.demo.controller;

import com.practicetask.demo.model.Employee;
import com.practicetask.demo.service.EmployeeServiceInterface;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeServiceInterface employeeServiceInterface;

   /* public EmployeeController(EmployeeServiceInterface employeeServiceInterface) {
        this.employeeServiceInterface = employeeServiceInterface;
    }*/

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeServiceInterface.saveEmployee(employee);
    }
    @GetMapping
    public List<Employee> getAllEmployee(){
        return employeeServiceInterface.getAllEmployee();
    }
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        return employeeServiceInterface.getEmployeeById(id);
    }
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){
        employeeServiceInterface.deleteEmployee(id);
        return "Employee Deleted Successfully";
    }



}
