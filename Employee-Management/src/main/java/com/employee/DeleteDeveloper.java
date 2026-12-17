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

@WebServlet("/delete")
public class DeleteDeveloper extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id=Integer.parseInt(req.getParameter("employee-id"));
		
		String url="jdbc:postgresql://localhost:5432/employee-management";
		String user="postgres";
		String password="root";
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection connection = DriverManager.getConnection(url,user,password);
			PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM employee WHERE employee_id=?");
			
			preparedStatement.setInt(1, id);
			
			int rows = preparedStatement.executeUpdate();
			PrintWriter printWriter = resp.getWriter();
			if(rows!=0) {
		       printWriter.print("<h1>Deleted Successfully</h1>");
			}
			else {
			   printWriter.print("<h1>ID Not Found</h1>");
			} 
			connection.close();
		    }catch(ClassNotFoundException e) {
			  e.printStackTrace();
		    }catch(SQLException e) {
			  e.printStackTrace();
		    }
	}

}
