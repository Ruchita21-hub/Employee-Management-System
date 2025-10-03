package com.tka.entity;

public class Employee {

	private int id;
	private String name;
	private String department;
	private double salary;
	private String email;
	private String phone;

	// constructors, getters, setters
	public Employee() {
	}

	public Employee(String name, String department, double salary, String email, String phone) {
		this.name = name;
		this.department = department;
		this.salary = salary;
		this.email = email;
		this.phone = phone;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	// getters/setters...
	@Override
	public String toString() {
		return id + " | " + name + " | " + department + " | " + salary + " | " + email + " | " + phone;
	}
}
