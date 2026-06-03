package com.empapp.dao;

import java.util.List;

import com.empapp.dto.Employee;

public interface EmployeeDAO {

	void addEmployee(Employee e);  //CREATE
	
	Employee findById(Integer id); //READ
	
	List<Employee> findAll();  //READ
	
    Employee findByMail(String mail);
	
	Employee findByMailAndPassword(String mail, String password); //READ
	
	void updateEmployee(Employee e); //UPDATE
	
	void deleteById(Integer id); //DELETE
	
}
