package com.employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginEmployee extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//read data from form
		String employeeEmail = req.getParameter("email");
		String employeePassword = req.getParameter("password");
		//fetch employee from table based on email and password
		String url="jdbc:postgresql://localhost:5432/employee-management";
		String user="postgres";
		String password="root";
		
		try {
			Class.forName("org.postgresql.Driver");
			   Connection connection = DriverManager.getConnection(url,user,password);
			   PreparedStatement preparedStatement = connection.prepareStatement
					   ("SELECT * FROM employee WHERE employee_email=? and employee_password=?");
			   preparedStatement.setString(1, employeeEmail);
			   preparedStatement.setString(2, employeePassword);
			   
			   ResultSet resultSet = preparedStatement.executeQuery();
			   
			   PrintWriter printWriter = resp.getWriter();
			   
			   if(resultSet.next())
			   {
				   String role = resultSet.getString("employee_role");
				   //login success		   
			   if(role.equals("manager")) {
				   //do manger operations
				   RequestDispatcher requestDispatcher = req.getRequestDispatcher("manager.html");
				   requestDispatcher.include(req, resp);	      
			   }
			   else if(role.equals("developer")){
				   //do developer operations 
				   //store id in session object
				   HttpSession session = req.getSession();
				   session.setAttribute("developerId", resultSet.getInt("employee_id"));
				   
				   RequestDispatcher requestDispatcher = req.getRequestDispatcher("developer.html");
				   requestDispatcher.include(req, resp);	   
			   }
			   }
			   else {
				   //login failure
				   printWriter.print("<h1>Login Failure</h1>");
				   RequestDispatcher requestDispatcher = req.getRequestDispatcher("login.html");
				   requestDispatcher.include(req, resp);
			   }
			  
			   connection.close();
	         }catch(ClassNotFoundException e) {
		        e.printStackTrace();
	         }catch(SQLException e) {
		        e.printStackTrace();
	         }
             }
}