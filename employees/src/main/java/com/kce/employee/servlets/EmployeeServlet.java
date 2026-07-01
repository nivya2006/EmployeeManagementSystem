package com.kce.employee.servlets;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import com.kce.employee.entity.Employee;
import com.kce.employee.service.EmployeeService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
	EmployeeService admin=new EmployeeService();
	    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	            throws ServletException, IOException {
	        doPost(request, response); 
	    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		 String option=request.getParameter("option");
		 if(option.equals("edit")) {
			    int Id = Integer.parseInt(request.getParameter("id"));
			    request.setAttribute("id", Id);
			    request.getRequestDispatcher("edit.jsp").forward(request, response);
			}
		 if(option.equals("fetch")) {
			 List<Employee> list=admin.fetchAll();
			 if(list.isEmpty()) {
				 out.print("<h1>No Records Exists!</h1>");
			 }
			 else {
				 RequestDispatcher rd=request.getRequestDispatcher("/Fetch.jsp");
				 request.setAttribute("list", list);
				 rd.forward(request, response);
			 }
			}
		 
		 if(option.equals("create")) {
			 Employee _employee=new Employee();
			 _employee.setName(request.getParameter("name"));
			 _employee.setDept(request.getParameter("dept"));
			 _employee.setDesignation(request.getParameter("designation"));
			 _employee.setSalary(Double.parseDouble(request.getParameter("salary")));
			 String result=admin.insert(_employee);
			 if(result.equals("SUCCESS")) {
				   out.print("<h1>Added Successfully!</h1>");
			 }
		 }
		 else if(option.equals("update")) {
			 Employee _employee=new Employee();
			 _employee.setName(request.getParameter("name"));
			 _employee.setDept(request.getParameter("dept"));
			 _employee.setDesignation(request.getParameter("designation"));
			 _employee.setSalary(Double.parseDouble(request.getParameter("salary")));
			 String result=admin.update(_employee,Integer.parseInt(request.getParameter("id")));
			 if(result.equals("SUCCESS")) {
				   out.print("<h1>Updated Successfully!</h1>");
			 }
		 }
		 else if(option.equalsIgnoreCase("fetchbyid")) {
			 int id=Integer.parseInt(request.getParameter("id"));
			 Employee _employee=admin.fetch(id);
			 if(_employee==null) out.print("<h1>Data doesn't Exists</h1>");
			 else {
				 out.print("<h1>Id:"+_employee.getEmpId()+"</h1><br><h1>Name:"+_employee.getName()+"</h1><br><h1>Dept:"+_employee.getDept()
				 +"</h1><br><h1>Designation:"+_employee.getDesignation()+"</h1><br><h1>Salary:"+_employee.getSalary()+"</h1>");
			 }
		 }
		 else if(option.equals("fetchAll")) {
			 List<Employee> list=admin.fetchAll();
			 if(list.isEmpty()) {
				 out.print("<h1>No Records Exists!</h1>");
			 }
			 else {
				 RequestDispatcher rd=request.getRequestDispatcher("/displayAll.jsp");
				 request.setAttribute("list", list);
				 rd.forward(request, response);
			 }
		 }
		 else if(option.equals("delete")) {
			 int id=Integer.parseInt(request.getParameter("id"));
			 String result=admin.delete(id);
				 if(result.equals("SUCCESS")) {
					   out.print("<h1>Deleted Successfully!</h1>");
				 }
				 else out.print("<h1>Error occured!</h1>");
			 }
		 }
		 
	}


