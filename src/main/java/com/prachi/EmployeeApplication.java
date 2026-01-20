package com.prachi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeApplication implements CommandLineRunner {

	public static void main(String[] args)
	{
		SpringApplication.run(EmployeeApplication.class, args);
	}
	
	@Autowired
	EmployeeRepository employeeRepository;
	
	@Override
	public void run(String... args) throws Exception
	{
		boolean ans = employeeRepository.existsById(20);
		System.err.println(ans);
		
		// employeeRepository.findAllById(Arrays.asList(2,4,6,8) ).forEach(b->System.err.println(b) ) ;
		
		
		
		long count = employeeRepository.count();
		System.err.println(count);      // Returns the number of entities available.
        //  Returns: the number of entities.
		
		
		// employeeRepository.deleteAllById(null);
		// employeeRepository.deleteById(3);
		
		
		
		//employeeRepository.deleteAll();
		
		
		if(employeeRepository.existsById(20)  )
				{
			employeeRepository.deleteById(3);
				}
		else
		{
			System.err.println("Not Exists");
		}
		
//		
//		Optional<Employee> byId = employeeRepository.findById(20);
//		
//		if(byId.isPresent() )
//		{
//			System.err.println(byId.get() );
//		}
//		else
//		{
//			System.err.println("Not Found");
//		}
		
		
		
		
		
		
		
		
//		Iterable<Employee> employee = employeeRepository.findAll();
//		
//		employee.forEach(i-> System.err.println(i) );
//		
		
		
		
		
		
//		Employee e1 = new Employee();
//
//		e1.setFirstName("Alice");
		
//		e1.setLastName("Johnson");
//		e1.setEmail("alice.johnson@example.com");
//		e1.setPhoneNumber("9876543210");
//		e1.setJobTitle("HR Manager");
//		e1.setDepartment("Human Resources");
//		e1.setSalary(65000.00);
//		e1.setHireDate(LocalDate.of(2023, 6, 10));
//		e1.setActive(true);
//		e1.setCreatedAt(LocalDateTime.now());
//		
//		employeeRepository.save(e1);
		
		
		
		
//		   for (int i = 1; i <= 40; i++) {
//	            Employee e = new Employee();
//	            e.setFirstName("First" + i);
//	            e.setLastName("Last" + i);
//	            e.setEmail("user" + i + "@example.com");
//	            e.setPhoneNumber("90000000" + String.format("%02d", i));
//	            e.setJobTitle("Job Title " + i);
//	            e.setDepartment("Department " + ((i % 5) + 1));
//	            e.setSalary(50000.0 + i * 1000);
//	            e.setHireDate(LocalDate.of(2023, (i % 12) + 1, (i % 28) + 1));
//	            e.setActive(i % 2 == 0);
//	            e.setCreatedAt(LocalDateTime.now());
//
//	            employeeRepository.save(e);
		  // }
		
		
		
		
		
		
//		List<Employee> employees = new ArrayList<>();
//
//		for (int i = 1; i <= 40; i++) {
//		    Employee e = new Employee();
//		    e.setFirstName("First" + i);
//		    e.setLastName("Last" + i);
//		    e.setEmail("user" + i + "@example.com");
//		    e.setPhoneNumber("90000000" + String.format("%02d", i));
//		    e.setJobTitle("Job Title " + i);
//		    e.setDepartment("Department " + ((i % 5) + 1));
//		    e.setSalary(50000.0 + i * 1000);
//		    e.setHireDate(LocalDate.of(2023, (i % 12) + 1, (i % 28) + 1));
//		    e.setActive(i % 2 == 0);
//		    e.setCreatedAt(LocalDateTime.now());
//
//		    employees.add(e);
//		}
//
//		employeeRepository.saveAll(employees);
//		System.out.println("✅ 40 Employees inserted in one batch!");

		
		
	}

}
