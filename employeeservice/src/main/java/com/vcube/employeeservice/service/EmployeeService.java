package com.vcube.employeeservice.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.vcube.employeeservice.entity.Employee;
import com.vcube.employeeservice.openfeign.EmployeeAdressFeign;
import com.vcube.employeeservice.repository.EmployeeRepository;
import com.vcube.employeeservice.response.AdressResponse;
import com.vcube.employeeservice.response.EmployeeResponse;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository empRepo;
	
	@Autowired
	ModelMapper mapper;
	
	//@Autowired
	//RestTemplate rt;
	
	@Autowired
	WebClient webClient;
	
	@Autowired
	private EmployeeAdressFeign addressClient;
	
	public Employee addEmployee(Employee emp)
	{
		return empRepo.save(emp);
	}
	
	// ************** OpenFiegn ****************
	public EmployeeResponse getEmployeeById(Integer id)
	{
		Employee emp= empRepo.findById(id).get();
		
		AdressResponse ar= addressClient.getAddressById(id);
		EmployeeResponse er=mapper.map(emp, EmployeeResponse.class);
		
		er.setAdrResponse(ar);
		
		return er;
		
	}
	
	// ************* WebClient ***************
	/*public EmployeeResponse getEmployeeById(Integer id)
	{
		Employee emp= empRepo.findById(id).get();
		
		AdressResponse ar= webClient.get().uri("getAddress/{id}",id).retrieve().bodyToMono(AdressResponse.class).block();
		
		EmployeeResponse er=mapper.map(emp, EmployeeResponse.class);
		
		er.setAdrResponse(ar);
		
		return er;
		
	}*/
	
	//       ********* By Using Rest Template *************
	/*public EmployeeResponse getEmployeeById(Integer id)
	{
		Employee emp= empRepo.findById(id).get();
		
		AdressResponse adressResponse= rt.getForObject("http://localhost:8888/getAddress/{id}", AdressResponse.class,id);
		
		EmployeeResponse empResponse= mapper.map(emp, EmployeeResponse.class);
		
		empResponse.setAdrResponse(adressResponse);
		
		return empResponse;	
	}*/
	
}
