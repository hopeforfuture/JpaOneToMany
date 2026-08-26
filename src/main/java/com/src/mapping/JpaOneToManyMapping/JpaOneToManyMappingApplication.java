package com.src.mapping.JpaOneToManyMapping;

import com.src.mapping.JpaOneToManyMapping.model.Employee;
import com.src.mapping.JpaOneToManyMapping.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class JpaOneToManyMappingApplication {

	public static void main(String[] args) {

	    ApplicationContext context = SpringApplication.run(JpaOneToManyMappingApplication.class, args);
		System.out.println("Jpa One to Many Mapping Demo");
		EmployeeService employeeService = context.getBean(EmployeeService.class);
		String dept_name = "";
		String name = "";
		String email = "";

		try(Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter department name: ");
			dept_name = sc.nextLine();
			System.out.println("Enter user name: ");
			name = sc.nextLine();
			System.out.println("Enter user email: ");
			email = sc.next();
			Employee e = new Employee();
			e.setName(name);
			e.setEmail(email);
			employeeService.addEmployeeByDeptName(dept_name, e);
			System.out.println("Department and employee added successfully");

			List<Employee> employeeList = employeeService.getEmployees();
			for(Employee emp : employeeList) {
				System.out.println("Id: " + emp.getId() + " Name: " + emp.getName() + " Email: " + emp.getEmail() + " Department: " + emp.getDepartment().getName());
			}
		}
	}

}
