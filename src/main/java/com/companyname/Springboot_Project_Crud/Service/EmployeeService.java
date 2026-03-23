package com.companyname.Springboot_Project_Crud.Service;

import com.companyname.Springboot_Project_Crud.Entity.Employee;
import com.companyname.Springboot_Project_Crud.Repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }
}
