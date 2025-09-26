package com.Employee.Management.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Employee.Management.Entities.Employee;
import com.Employee.Management.Exceptions.EmployeeNotFoundException;
import com.Employee.Management.Repository.EmployeeRepository;

@RestController
@CrossOrigin(origins="http://localhost:4200")
public class EmployeeController {
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@GetMapping("/employees")
	public List<Employee> getallEmployees()
	{
		return employeeRepository.findAll();
	}
	
	@PostMapping("/employees")
	public Employee createEmployee(@RequestBody Employee emp)
	{
		return employeeRepository.save(emp);
	}
	
	@GetMapping("/employees/{empid}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable int empid)
	{
		Employee emp = employeeRepository.findById(empid)
		        .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id " + empid));
		
		return ResponseEntity.ok(emp);
		
		
	}
	@PutMapping("employees/{empid}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable int empid,@RequestBody Employee employeedetails)
	{
		Employee emp = employeeRepository.findById(empid)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with Id "+empid));
		
		emp.setName(employeedetails.getName());
		emp.setDesignation(employeedetails.getDesignation());
		emp.setSalary(employeedetails.getSalary());
		employeeRepository.save(emp);
		return ResponseEntity.ok(emp);
	}
	
	@DeleteMapping("employees/{empid}")
	public ResponseEntity<Map<String,Boolean>> deleteEmployee(@PathVariable int empid)
	{
		Employee emp = employeeRepository.findById(empid).orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id "+empid));
		employeeRepository.delete(emp);
		Map<String,Boolean> response = new HashMap<String,Boolean>();
		response.put("Deleted",true);
		return ResponseEntity.ok(response);
	}
	
}
