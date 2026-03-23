package com.companyname.Springboot_Project_Crud.Repository;

import com.companyname.Springboot_Project_Crud.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long>  {
}
