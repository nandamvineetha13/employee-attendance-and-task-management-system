package com.employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterManager extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//read data from form
		int managerId = Integer.parseInt(req.getParameter("manager-id"));
		String managerName = req.getParameter("manager-name");
		String managerEmail = req.getParameter("manager-email");
		String managerPassword = req.getParameter("manager-password");
		String managerPhonenumber = req.getParameter("manager-phonenumber");
		double managerSalary = Double.parseDouble(req.getParameter("manager-salary"));
		
		//we need to do insert operation and store all this data in database using jdbc
		String url="jdbc:postgresql://localhost:5432/employee-management";
		String user="postgres";
		String password="root";
		
		try {
			Class.forName("org.postgresql.Driver");
			   Connection connection = DriverManager.getConnection(url,user,password);
			   PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO employee VALUES(?,?,?,?,?,?,?)");
			   preparedStatement.setInt(1, managerId);
			   preparedStatement.setString(2, managerName);
			   preparedStatement.setString(3, managerEmail);
			   preparedStatement.setString(4, managerPassword);
			   preparedStatement.setString(5, managerPhonenumber);
			   preparedStatement.setDouble(6, managerSalary);
			   preparedStatement.setString(7, "manager");//set role explicitly
			   
			   int rows = preparedStatement.executeUpdate();
			   PrintWriter printWriter = resp.getWriter();
			   if(rows!=0) {
				   printWriter.print("<h1>Manager Registered Successfully</h1>");
			   }
			   else {
				   printWriter.print("<h1>Registration Failed</h1>");
			   } 
			   
			
		    }catch(ClassNotFoundException e) {
			  e.printStackTrace();
		    }catch(SQLException e) {
			  e.printStackTrace();
		    }
	        }
 }
