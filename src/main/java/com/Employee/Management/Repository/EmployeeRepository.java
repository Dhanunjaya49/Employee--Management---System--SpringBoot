package com.Employee.Management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Employee.Management.Entities.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {

}
