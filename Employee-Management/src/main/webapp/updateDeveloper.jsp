<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String updateOption=request.getParameter("update-option");
session.setAttribute("updateOption",updateOption);

if(updateOption.equals("Name")){
%>	
<form action="updateDeveloper">
Enter New Name : <input type="text" name="newName"><br><br>
<input type="submit" value="UPDATE">
</form>
<%}
else if(updateOption.equals("Email")){
%>	
<form action="updateDeveloper">
Enter New Email : <input type="text" name="newEmail"><br><br>
<input type="submit" value="UPDATE">
</form>
<%}
else if(updateOption.equals("PhoneNumber")){
%>
<form action="updateDeveloper">
Enter New PhoneNumber : <input type="text" name="newPhoneNumber"><br><br>
<input type="submit" value="UPDATE">
</form>
<%} %>
</body>
</html>