package com.vcube.employeeservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="Employee72")
public class Employee {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	Integer id;
	
	String name;
	String city;
	Integer age;
	Double salary;
}
