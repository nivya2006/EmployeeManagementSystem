<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="com.kce.employee.entity.Employee"%>
<%@page import="java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="EmployeeServlet" method="post">
		<p>
			Enter ID:<select name="id">
				<%
				List<Employee> list = (List<Employee>) request.getAttribute("list");
					for (Employee _employee : list) {
				%>
				<option value="<%= _employee.getEmpId() %>"><%= _employee.getEmpId() %></option>
				<%
				}
				%>
			</select>
		</p>
		<p>
			<button type="sumbit" name="option" value="fetchById">Search</button>
		</p>
	</form>
</body>
</html>