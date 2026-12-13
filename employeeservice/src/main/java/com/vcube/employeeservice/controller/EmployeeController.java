package com.vcube.employeeservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.employeeservice.entity.Employee;
import com.vcube.employeeservice.response.EmployeeResponse;
import com.vcube.employeeservice.service.EmployeeService;


@RestController
public class EmployeeController {

	@Autowired
	EmployeeService empService;
	
	//localhost:9898/addEmp
	@PostMapping("addEmp")
	Employee addEmployee(@RequestBody Employee emp)
	{
		return empService.addEmployee(emp);
	}
	
	//localhost:9898/getEmp/1
	@GetMapping("getEmp/{id}")
	EmployeeResponse getEmployeeById(@PathVariable Integer id)
	{
		return empService.getEmployeeById(id);
	}
}
