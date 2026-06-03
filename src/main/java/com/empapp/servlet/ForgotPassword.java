package com.empapp.servlet;

import java.io.IOException;

import com.empapp.dao.EmployeeDAO;
import com.empapp.dao.impl.EmployeeDAOImpl;
import com.empapp.dto.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/forgotPassword")
public class ForgotPassword extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//1. Retriveing the emp data based on mail ID
		//2. If emp obj is retreived then only perform update.
		
		EmployeeDAO edao=new EmployeeDAOImpl();
		Employee e=edao.findByMail(req.getParameter("mail"));
		if(e!=null) {
			
			if(req.getParameter("password").equals(req.getParameter("confirm"))) {
				e.setPassword(req.getParameter("password"));
				edao.updateEmployee(e);
				req.setAttribute("success", "Password updated successfully!");
				req.getRequestDispatcher("login.jsp").forward(req, resp);
			}
			else {
				req.setAttribute("error", "Password mismatch!");
				req.getRequestDispatcher("forgot.jsp").forward(req, resp);
				
			}
		}
		else {
			req.setAttribute("error", "User not found!");
			req.getRequestDispatcher("forgot.jsp").forward(req, resp);
		}
	}
}
