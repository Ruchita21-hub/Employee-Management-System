package com.tka.controller;

import java.util.*;
import com.tka.dao.EmployeeDAO;
import com.tka.entity.Employee;

public class EmployeeController {

	public static void main(String[] args) {
		
		
		    Scanner sc = new Scanner(System.in);
		    EmployeeDAO dao = new EmployeeDAO();

		    while (true) {
	            System.out.println("\n=== Employee Management System ===");
	            System.out.println("1. Add Employee");
	            System.out.println("2. View All Employees");
	            System.out.println("3. Update Employee");
	            System.out.println("4. Delete Employee");
	            System.out.println("5. Exit");
	            System.out.print("Choose option: ");

	            String choiceStr = sc.nextLine();
	            if (choiceStr.isEmpty()) continue; // skip if enter pressed without input
	            int ch = Integer.parseInt(choiceStr);

	            switch (ch) {
	                case 1:
	                    System.out.print("Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Department: ");
	                    String dept = sc.nextLine();

	                    System.out.print("Salary: ");
	                    double salary = Double.parseDouble(sc.nextLine());  // ✅ FIXED

	                    System.out.print("Email: ");
	                    String email = sc.nextLine();

	                    System.out.print("Phone: ");
	                    String phone = sc.nextLine();

	                    Employee emp = new Employee(name, dept, salary, email, phone);
	                    System.out.println(dao.addEmployee(emp) > 0 ? "Employee Added!" : "Failed to add.");
	                    break;

	                case 2:
	                    List<Employee> list = dao.getAllEmployees();
	                    if (list.isEmpty()) {
	                        System.out.println("No employees found.");
	                    } else {
	                        list.forEach(System.out::println);
	                    }
	                    break;

//	                case 3:
//	                    System.out.print("Enter employee ID to update: ");
//	                    int idU = Integer.parseInt(sc.nextLine());  // ✅ FIXED
//
//	                    System.out.print("New Name: ");
//	                    String newName = sc.nextLine();
//
//	                    System.out.print("New Department: ");
//	                    String newDept = sc.nextLine();
//
//	                    System.out.print("New Salary: ");
//	                    double newSalary = Double.parseDouble(sc.nextLine());  // ✅ FIXED
//
//	                    System.out.print("New Email: ");
//	                    String newEmail = sc.nextLine();
//
//	                    System.out.print("New Phone: ");
//	                    String newPhone = sc.nextLine();
//
//	                    Employee empU = new Employee(newName, newDept, newSalary, newEmail, newPhone);
//	                    empU.setId(idU);
//	                    System.out.println(dao.updateEmployee(empU) > 0 ? "Employee Updated!" : "Update failed.");
//	                    break;
//
//	                case 4:
//	                    System.out.print("Enter employee ID to delete: ");
//	                    int idD = Integer.parseInt(sc.nextLine());  // ✅ FIXED
//	                    System.out.println(dao.deleteEmployee(idD) > 0 ? "Deleted successfully!" : "Delete failed.");
//	                    break;

	                case 5:
	                    System.out.println("Exiting... Bye!");
	                    sc.close();
	                    System.exit(0);
	            }
	}
}
}


