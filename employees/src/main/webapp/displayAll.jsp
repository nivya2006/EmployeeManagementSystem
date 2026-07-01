<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="com.kce.employee.entity.Employee" %>
    <%@page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
  List<Employee> list=(List<Employee>)request.getAttribute("list");
  if(list==null){
	  out.print("<h1>No Record Exists</h1>");
  } 
 else { %>
  <table border="1">
      <tr>
          <th>EmployeeId</th>
          <th>Name</th>
          <th>Department</th>
          <th>Designation</th>
          <th>Salary</th>
          <th>Operations</th>
      </tr>
      <% for(Employee _employee: list) { %>
          <tr>
              <td><%= _employee.getEmpId() %></td>
              <td><%= _employee.getName() %></td>
              <td><%= _employee.getDept() %></td>
              <td><%= _employee.getDesignation() %></td>
              <td><%= _employee.getSalary() %></td>
              <td>
              <form action="EmployeeServlet" method="post" >
                  <input type="hidden" name="id" value="<%= _employee.getEmpId() %>">
                      <button type="submit" name="option" value="edit">Edit</button>
                      <button type="submit" name="option" value="delete">Delete</button>
                      </form>
              </td>
          </tr>
      <% } %>
  </table>
<% } %>
</body>
</html>