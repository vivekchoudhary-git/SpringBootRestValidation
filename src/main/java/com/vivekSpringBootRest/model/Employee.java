package com.vivekSpringBootRest.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "employee_110124")
@Setter
@Getter
public class Employee {

	// Method-1 to generate emp_id sequentially from 1	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@NotNull(message = "employee id can not be null")
	@Column(name = "emp_id")
	private int empid;
	
	@NotNull(message = "employee name can not be null")
	@NotEmpty(message = "employee name can not be empty")
	@Size(min = 3,max = 20,message = "name length must be between 3 to 10")
	@Column(name = "emp_name")
	private String name;
	
	@NotNull(message = "employee designation can not be null")
	@NotEmpty(message = "employee designation can not be empty")
	@Size(min = 5,max = 25,message = "designation length must be between 5 to 15")
	@Column(name = "emp_designation")
	private String designation;
	
	@NotEmpty(message = "mobile number can not be empty")
	@Pattern(regexp = "^[0-9]{10}$",message = "mobile no must be of 10 digit")
	@Column(name = "emp_mobileno")
	private String mobileno;
	
	@Email(message = "Please enter valid email")
	@NotEmpty(message = "email can not be empty")
	@Column(name = "emp_email")
	private String email;
	
	@NotNull(message = "employee salary can not be null")
	@Min(value = 5000,message = "minimum salary is Rs 5000")
	@Max(value = 100000,message = "maximum salary is Rs 100000")
	@Column(name = "emp_salary")
	private int salary;
	
}


// ========================== Notes ==============================================

//  Method-2 to generate emp_id sequentially from 1	

//	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_id")
//	@SequenceGenerator(name = "emp_id", sequenceName = "emp_id", allocationSize = 1)
//	@Column(name = "emp_id")

