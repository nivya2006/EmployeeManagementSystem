<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <% int id = (Integer) request.getAttribute("id"); %>
<form action="EmployeeServlet" method="post">
<input type="hidden" name="id" value="<%= id %>">
<p>Name:<input type="text" name="name"></p>
<p>Department:<input type="text" name="dept"></p>
<p>Designation:<input type="text" name="designation"></p>
<p>Salary:<input type="text" name="salary"></p>
<p><button type="submit" name="option" value="update">Update</button></p>
</form>
</body>
</html>