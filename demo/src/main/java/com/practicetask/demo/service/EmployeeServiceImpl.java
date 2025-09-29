package com.practicetask.demo.service;

import com.practicetask.demo.model.Employee;
import com.practicetask.demo.repository.EmployeeInterface;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeServiceInterface {
     private final EmployeeInterface employeeInterface;
    //constructor injection
   /* public EmployeeServiceImpl(EmployeeInterface employeeInterface) {
        this.employeeInterface = employeeInterface;
    }*/

    @Override
    public Employee saveEmployee(Employee employee){
        //buisness logic
        //example-email already exist na ho
        return employeeInterface.save(employee);
    }
    @Override
    public List<Employee> getAllEmployee(){
        return employeeInterface.findAll();
    }
    public Employee getEmployeeById(Long id){
        return employeeInterface.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));
    }

    @Override
    public void deleteEmployee(Long id) {
         employeeInterface.deleteById(id);
    }

}
