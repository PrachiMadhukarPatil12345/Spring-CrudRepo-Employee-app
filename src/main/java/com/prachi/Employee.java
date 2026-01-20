package com.prachi;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity


public class Employee
{
	
	@GeneratedValue(strategy=GenerationType.IDENTITY)        // mysql
	@Id
	Integer id;

	
	private String firstName;
	private String lastName;
	private String email;
	private String phoneNumber;
	private String jobTitle;
	private String department;
	private Double salary;
	private LocalDate hireDate;
	private Boolean active;

	private LocalDateTime createdAt;
	
}
