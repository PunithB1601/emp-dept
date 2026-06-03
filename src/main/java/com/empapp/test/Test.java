package com.empapp.test;

import java.util.List;
import java.util.Scanner;

import com.empapp.dao.EmployeeDAO;
import com.empapp.dao.impl.EmployeeDAOImpl;
import com.empapp.dto.Employee;

public class Test {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		EmployeeDAO edao=new EmployeeDAOImpl();
	/**	Employee e=new Employee();
		
		
		System.out.println("Enter the employee name:");
		//String name=sc.next();
		//e.setName(name);
		e.setName(sc.next());
		
		System.out.println("Enter the job role:");
		e.setJob(sc.next());
		System.out.println("Enter the salary:");
		e.setSal(sc.nextDouble());
		System.out.println("Enter the Dept Number:");
		e.setDno(sc.nextInt());
		System.out.println("Enter the Mail ID:");
		e.setMail(sc.next());
		System.out.println("Enter the Password:");
		e.setPassword(sc.next());
		
		edao.addEmployee(e);
		System.out.println("Data added successfully!");
	}
	
	**/
	
/**	System.out.println("Enter the ID:");
	Employee empl=edao.findById(sc.nextInt());
	System.out.println(empl);
	}
	**/
	/**	System.out.println("Enter the mail ID:");
		String mail=sc.next();
		System.out.println("Enter the password:");
		String password=sc.next();
		
		Employee e=edao.findByMailAndPassword(mail, password);
		if(e!=null) {
			System.out.println("Login success");
			System.out.println(e);
		}
		else {
			System.out.println("Failed to login");
		}**/
		
	/**	List<Employee> empList=edao.findAll();
		for(Employee e:empList) {
			System.out.println(e);
		}
		**/
		
		System.out.println("enter the Emp ID:");
		Integer id=sc.nextInt();
		Employee e=edao.findById(id);
		System.out.println("Before update");
		System.out.println(e);
		
		System.out.println("Enter the field to be updated:");
		System.out.println("1. NAME");
		System.out.println("2. JOB");
		System.out.println("3. SAL");
		System.out.println("4. DNO");
		System.out.println("5. MAIL");
		System.out.println("6. PASSWORD");
		
		Integer choice=sc.nextInt();
		switch(choice) {
		
		case 1: System.out.println("Enter the name to be updated");
		e.setName(sc.next());
		break;
		
		case 2: System.out.println("Enter the Job role to be updated:");
		e.setJob(sc.next());
		break;
		
		case 3: System.out.println("Enter the Salary to be updated:");
		e.setSal(sc.nextDouble());
		break;
		
		case 4:  System.out.println("Enter the Dno to be updated:");
		e.setDno(sc.nextInt());
		break;
		
		case 5: System.out.println("Enter the Mail to be updated:");
		e.setMail(sc.next());
		break;
		
		case 6: System.out.println("Enter the Password to be updated:");
		e.setPassword(sc.next());
		break;
		
		default: System.out.println("Invalid choice");
		}
		
		edao.updateEmployee(e);
		System.out.println("Data modified");
		System.out.println("After update:");
		System.out.println(e);
	}	
}
