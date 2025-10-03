package com.tka.dao;

import java.sql.*;
import java.util.*;
import com.tka.entity.Employee;
import com.tka.util.DBConnection;


public class EmployeeDAO {


	    public int addEmployee(Employee emp) {
	        String sql = "INSERT INTO employee(name, department, salary, email, phone) VALUES (?,?,?,?,?)";
	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement pst = con.prepareStatement(sql)) {
	            pst.setString(1, emp.getName());
	            pst.setString(2, emp.getDepartment());
	            pst.setDouble(3, emp.getSalary());
	            pst.setString(4, emp.getEmail());
	            pst.setString(5, emp.getPhone());
	            return pst.executeUpdate();
	        } catch (Exception e) {
	            e.printStackTrace();
	            return 0;
	        }
	    }

	    public List<Employee> getAllEmployees() {
	        List<Employee> list = new ArrayList<>();
	        String sql = "SELECT * FROM employee";
	        try (Connection con = DBConnection.getConnection();
	             Statement st = con.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                Employee emp = new Employee();
	                emp.setId(rs.getInt("id"));
	                emp.setName(rs.getString("name"));
	                emp.setDepartment(rs.getString("department"));
	                emp.setSalary(rs.getDouble("salary"));
	                emp.setEmail(rs.getString("email"));
	                emp.setPhone(rs.getString("phone"));
	                list.add(emp);
	            }
	        } catch (Exception e) { e.printStackTrace(); }
	        return list;
	    }

	    // similarly add updateEmployee(Employee emp) and deleteEmployee(int id)
	}



