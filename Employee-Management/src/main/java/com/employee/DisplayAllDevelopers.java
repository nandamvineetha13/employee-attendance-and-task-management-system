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

@WebServlet("/viewDeveloper")
public class DisplayAllDevelopers extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url="jdbc:postgresql://localhost:5432/employee-management";
		 String user="postgres";
		 String password="root";
		 
		 try {
			 Class.forName("org.postgresql.Driver");
			 Connection connection = DriverManager.getConnection(url,user,password);
			 PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM employee WHERE employee_role=?");
			
			 preparedStatement.setString(1, "developer");//set role explicitly
						   
			 ResultSet resultSet = preparedStatement.executeQuery();
			 
			 req.setAttribute("developers", resultSet);
			 
			 RequestDispatcher requestDispatcher = req.getRequestDispatcher("displayDeveloper.jsp");
			 requestDispatcher.forward(req, resp);
			    
				}catch(ClassNotFoundException e) {
					e.printStackTrace();
				}catch(SQLException e) {
				    e.printStackTrace();
				}
	            }

}
