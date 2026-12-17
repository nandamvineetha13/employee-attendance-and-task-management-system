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

@WebServlet("/verifyEmail")
public class EmailVerification extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	   //read email from form
	   String email = req.getParameter("email");
				
	   String url="jdbc:postgresql://localhost:5432/employee-management";
	   String user="postgres";
	   String password="root";
	   
	   try {
			Class.forName("org.postgresql.Driver");
			   Connection connection = DriverManager.getConnection(url,user,password);
			   PreparedStatement preparedStatement = connection.prepareStatement
					   ("SELECT * FROM employee WHERE employee_email=?");
			   preparedStatement.setString(1, email);
			   
			   ResultSet resultSet = preparedStatement.executeQuery();
			   
			   PrintWriter printWriter = resp.getWriter();
			   
			   //check employee present or not
			   if(resultSet.next())
			   {
				   RequestDispatcher requestDispatcher = req.getRequestDispatcher("takeNewPassword.html");
				   requestDispatcher.include(req, resp);		   
			   }
			   else
			   {
				   printWriter.print("<h1>INVALID EMAILID</h1>");
			   }
			   connection.close();
	         }catch(ClassNotFoundException e) {
		        e.printStackTrace();
	         }catch(SQLException e) {
		        e.printStackTrace();
	         }
            }
    
}

