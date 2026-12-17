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

@WebServlet("/addDeveloper")
public class AddDeveloper extends HttpServlet
{
   @Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	 //read data from form
	 int employeeId = Integer.parseInt(req.getParameter("employee-id"));
	 String employeeName = req.getParameter("employee-name");
	 String employeeEmail = req.getParameter("employee-email");
	 String employeePassword = req.getParameter("employee-password");
	 String employeePhonenumber = req.getParameter("employee-phonenumber");
	 double employeeSalary = Double.parseDouble(req.getParameter("employee-salary"));
	   
	 String url="jdbc:postgresql://localhost:5432/employee-management";
	 String user="postgres";
	 String password="root";
			
	 try {
	 Class.forName("org.postgresql.Driver");
	 Connection connection = DriverManager.getConnection(url,user,password);
	 PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO employee VALUES(?,?,?,?,?,?,?)");
	 preparedStatement.setInt(1, employeeId);
	 preparedStatement.setString(2, employeeName);
	 preparedStatement.setString(3, employeeEmail);
	 preparedStatement.setString(4, employeePassword);
	 preparedStatement.setString(5, employeePhonenumber);
	 preparedStatement.setDouble(6, employeeSalary);
	 preparedStatement.setString(7, "developer");//set role explicitly
				   
	 int rows = preparedStatement.executeUpdate();
	 PrintWriter printWriter = resp.getWriter();
	 if(rows!=0) {
		printWriter.print("<h1>Developer Added Successfully</h1>");
		}
		else {
		printWriter.print("<h1>Failed to Add Developer</h1>");
		} 
		
	    connection.close();
	    
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
		    e.printStackTrace();
		}
		}
}
