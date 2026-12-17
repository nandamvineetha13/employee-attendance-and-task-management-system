<%@ page import="java.sql.ResultSet" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>All Developers</h1>

<%
ResultSet resultSet = (ResultSet)request.getAttribute("developers");

while(resultSet.next())
{
%>
ID: <%= resultSet.getInt(1) %><br>
NAME: <%= resultSet.getString(2) %><br>
EMAIL: <%= resultSet.getString(3) %><br>
PASSWORD: <%= resultSet.getString(4) %><br>
PHONE: <%= resultSet.getString(5) %><br>
SALARY: <%= resultSet.getDouble(6) %><br>
ROLE: <%= resultSet.getString(7) %><br>

<% 
}
%>	

</body>
</html>