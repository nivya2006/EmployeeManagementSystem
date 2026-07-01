package com.kce.employee.service;

import java.util.List;

import com.kce.employee.dao.EmployeeDAO;
import com.kce.employee.entity.Employee;

public class EmployeeService {
       EmployeeDAO dao;
       public String insert(Employee employee) {
    	   if(employee.getName()!=null&&employee.getDept()!=null&&employee.getSalary()>0.0&&employee.getDesignation()!=null) {
    		   dao=new EmployeeDAO();
    		   dao.insert(employee);
    		   return "SUCCESS";
    	   }
    	   return "FAILED";
       }

		public String update(Employee employee, int id) {
			dao = new EmployeeDAO();
			Employee _employee = dao.fetchById(id);
			if (_employee != null) {
				if (employee.getName() != null && employee.getDept() != null && employee.getSalary() > 0.0
						&& employee.getDesignation() != null) {
					dao.updateById(employee, id);
					return "SUCCESS";
				}
			}
			return "FAILED";
		}
		public String delete(int id) {
			dao = new EmployeeDAO();
			Employee _employee = dao.fetchById(id);
			if (_employee != null) {
					dao.deleteById(id);
					return "SUCCESS";
				}
			return "FAILED";
		}
		public Employee fetch(int id) {
			dao = new EmployeeDAO();
			Employee _employee = dao.fetchById(id);
					return _employee;
		}
		public List<Employee> fetchAll(){
			dao = new EmployeeDAO();
			List<Employee> list=dao.fetchAll();
			return list;
		}
}
