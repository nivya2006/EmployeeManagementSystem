package com.kce.employee.dao;
import java.util.List;
import org.hibernate.Session;
import com.kce.employee.entity.Employee;
import com.kce.employee.util.HibernateUtil;

public class EmployeeDAO {
     Session session;
     public void insert(Employee employee) {
    	 session= HibernateUtil.getSessionFactory().openSession();
    	 session.getTransaction().begin();
    	 session.persist(employee);
    	 session.getTransaction().commit();
     }
     public void updateById(Employee employee,int id) {
    	 session= HibernateUtil.getSessionFactory().openSession();
    	 Employee _employee=session.get(Employee.class, id);
    	 session.getTransaction().begin();
    	 _employee.setName(employee.getName());
    	 _employee.setDept(employee.getDept());
    	 _employee.setDesignation(employee.getDesignation());
    	 session.merge(_employee);
    	 session.getTransaction().commit();
     }
     public void deleteById(int id) {
    	 session= HibernateUtil.getSessionFactory().openSession();
    	 Employee _employee=session.get(Employee.class, id);
    	 session.getTransaction().begin();
    	 session.remove(_employee);
    	 session.getTransaction().commit();
     }
     public Employee fetchById(int id) {
    	 session= HibernateUtil.getSessionFactory().openSession();
    	 Employee _employee=session.get(Employee.class, id);
    	 return _employee;
     }
     public List<Employee> fetchAll(){
    	 session= HibernateUtil.getSessionFactory().openSession();
    	 List<Employee> list=session.createQuery("from Employee").list();
    	 return list;
     }
     
     
}
