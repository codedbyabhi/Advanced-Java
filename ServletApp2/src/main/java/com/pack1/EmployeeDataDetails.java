package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/EmployeeDetails")
public class EmployeeDataDetails extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String name = req.getParameter("empName");
		String id = req.getParameter("empId");
		String salary = req.getParameter("empSalary");
		String exp = req.getParameter("empExp");
		
		System.out.println(name);
		System.out.println(id);
		System.out.println(salary);
		System.out.println(exp);
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		pw.println("<h1>Employee Name : "+name+"</h1>");
		pw.println("<h1>Employee Id : "+id+"</h1>");
		pw.println("<h1>Employee Salary : "+salary+"</h1>");
		pw.println("<h1>Employee Experience :  "+exp+"</h1>");
		
		
		
	}

}
