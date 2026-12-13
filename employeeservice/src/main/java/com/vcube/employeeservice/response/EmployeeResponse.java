package com.vcube.employeeservice.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeResponse {

	Integer id;
	
	String name;
	String city;
	Integer age;
	Double salary;
	
	AdressResponse adrResponse;
}
