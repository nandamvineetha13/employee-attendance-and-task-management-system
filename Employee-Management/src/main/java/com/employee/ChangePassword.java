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

@WebServlet("/changePassword")
public class ChangePassword extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//read data from form
		int id = Integer.parseInt(req.getParameter("id"));
		String newPassword = req.getParameter("password");
		
		String url="jdbc:postgresql://localhost:5432/employee-management";
		String user="postgres";
		String password="root";
		
		try {
			Class.forName("org.postgresql.Driver");
			   Connection connection = DriverManager.getConnection(url,user,password);
			   PreparedStatement preparedStatement = connection.prepareStatement
					   ("UPDATE employee SET employee_password=? WHERE employee_id=?");
			   preparedStatement.setString(1, newPassword);
			   preparedStatement.setInt(2, id);
			   
			   int rows = preparedStatement.executeUpdate();
			   
			   PrintWriter printWriter = resp.getWriter();
			   
			   if(rows!=0)
			   {
				   printWriter.print("<h1>PASSWORD CHANGED SUCCESSFULLY</h1>");
				   RequestDispatcher requestDispatcher = req.getRequestDispatcher("login.html");
				   requestDispatcher.include(req, resp);
			   }
			   else
			   {
				   printWriter.print("<h1>INVALID EMAILID OR REGISTER FIRST</h1>");
				   RequestDispatcher requestDispatcher = req.getRequestDispatcher("takeEmail.html");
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


