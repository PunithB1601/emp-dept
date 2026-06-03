package com.empapp.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.empapp.dao.EmployeeDAO;
import com.empapp.dto.Employee;
import com.empapp.utility.Connector;

public class EmployeeDAOImpl implements EmployeeDAO {

	private Connection con;
	
	public EmployeeDAOImpl() {
		this.con=Connector.requestConnection();
	}
	@Override
	public void addEmployee(Employee e) {
		String query="INSERT INTO EMPLOYEE VALUES (0,?,?,?,?,SYSDATE(),?,?)";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,e.getName());
			ps.setString(2, e.getJob());
			ps.setDouble(3, e.getSal());
			ps.setInt(4, e.getDno());
			ps.setString(5,e.getMail());
			ps.setString(6, e.getPassword());
			ps.executeUpdate();
			
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			System.out.println("Failed to add the data");
		}
	}

	@Override
	public Employee findById(Integer id) {
		String query="SELECT * FROM EMPLOYEE WHERE ID=?";
		Employee e=null;
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				e=new Employee();
				e.setId(rs.getInt("Id"));
				e.setName(rs.getString("NAME"));
				e.setJob(rs.getString("JOB"));
				e.setSal(rs.getDouble("SAL"));
				e.setDno(rs.getInt("DNO"));
				e.setCreatedAt(rs.getString("CREATED_AT"));	
				e.setMail(rs.getString("MAIL"));	
				e.setPassword(rs.getString("PASSWORD"));	
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			System.out.println("Failed to fetch the data");
		}
		return e;
	}

	@Override
	public List<Employee> findAll() {
		List<Employee> eList=new ArrayList<>();
		Employee e=null;
		String query="SELECT * FROM EMPLOYEE";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				e=new Employee();
				e.setId(rs.getInt("Id"));
				e.setName(rs.getString("NAME"));
				e.setJob(rs.getString("JOB"));
				e.setSal(rs.getDouble("SAL"));
				e.setDno(rs.getInt("DNO"));
				e.setCreatedAt(rs.getString("CREATED_AT"));	
				e.setMail(rs.getString("MAIL"));	
				e.setPassword(rs.getString("PASSWORD"));	
				eList.add(e);
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return eList;
	}

	@Override
	public Employee findByMailAndPassword(String mail, String password) {
		String query="SELECT * FROM EMPLOYEE WHERE MAIL=? AND PASSWORD=?";
		Employee e=null;
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, mail);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				e=new Employee();
				e.setId(rs.getInt("Id"));
				e.setName(rs.getString("NAME"));
				e.setJob(rs.getString("JOB"));
				e.setSal(rs.getDouble("SAL"));
				e.setDno(rs.getInt("DNO"));
				e.setCreatedAt(rs.getString("CREATED_AT"));	
				e.setMail(rs.getString("MAIL"));	
				e.setPassword(rs.getString("PASSWORD"));	
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return e;
	}

	@Override
	public void updateEmployee(Employee e) {
		String query="UPDATE EMPLOYEE SET NAME=?,JOB=?,SAL=?,DNO=?,MAIL=?,PASSWORD=? WHERE ID=?";
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, e.getName());
			ps.setString(2, e.getJob());
			ps.setDouble(3,e.getSal());
			ps.setInt(4, e.getDno());
			ps.setString(5, e.getMail());
			ps.setString(6, e.getPassword());
			ps.setInt(7, e.getId());
			ps.executeUpdate();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}

	@Override
	public void deleteById(Integer id) {
		// TODO Auto-generated method stub

	}
	@Override
	public Employee findByMail(String mail) {
		String query="SELECT * FROM EMPLOYEE WHERE MAIL=?";
		Employee e=null;
		try {
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, mail);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				e=new Employee();
				e.setId(rs.getInt("Id"));
				e.setName(rs.getString("NAME"));
				e.setJob(rs.getString("JOB"));
				e.setSal(rs.getDouble("SAL"));
				e.setDno(rs.getInt("DNO"));
				e.setCreatedAt(rs.getString("CREATED_AT"));	
				e.setMail(rs.getString("MAIL"));	
				e.setPassword(rs.getString("PASSWORD"));	
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return e;
	}

}
