package com.vcube.employeeservice.openfeign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.employeeservice.response.AdressResponse;

@FeignClient(
	    name = "adressservice",
	    url = "http://localhost:8888"
	)
public interface EmployeeAdressFeign {
	
	@GetMapping("/getAddress/{id}")
    public AdressResponse getAddressById(@PathVariable("id") Integer id);
	// OpenFeign generates the implementation automatically at runtime.
}
