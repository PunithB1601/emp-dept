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
import jakarta.servlet.http.HttpSession;

@WebServlet("/resetPassword")
public class ResetPassword extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		EmployeeDAO edao=new EmployeeDAOImpl();
		HttpSession session=req.getSession();
		Employee e=(Employee)session.getAttribute("employee");
		
		if(e.getPassword().equals(req.getParameter("currentPassword"))) {
			if(req.getParameter("newPassword").equals(req.getParameter("confirmPassword"))) {
				e.setPassword(req.getParameter("newPassword"));
				edao.updateEmployee(e);
				
				req.setAttribute("success", "Password updated succewssfully!");
				req.getRequestDispatcher("reset.jsp").forward(req, resp);
			}
			else {
				req.setAttribute("error", "Password mismatch!");
				req.getRequestDispatcher("reset.jsp").forward(req, resp);
			}
		}
		else {
			req.setAttribute("error","Invalid current password!");
			req.getRequestDispatcher("reset.jsp").forward(req, resp);
		}
	}
}
