package com.lab1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/PersonDetails")
public class PersonDetailsForm extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
				
		String name = req.getParameter("name");
		String age = req.getParameter("age");
		String mobile = req.getParameter("mobile");
		String email = req.getParameter("mail");
		String department = req.getParameter("dept");
		String salary = req.getParameter("salary");
		String city = req.getParameter("city");
		String designation = req.getParameter("designation");
		String experience = req.getParameter("experience");
		String joiningDate = req.getParameter("date");
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		pw.println("<h1>Name : "+name+"<h1>");
		pw.println("<h1>Age : "+age+"<h1>");
		pw.println("<h1>Mobile : "+mobile+"<h1>");
		pw.println("<h1>Email : "+email+"<h1>");
		pw.println("<h1>Department : "+department+"<h1>");
		pw.println("<h1>Salary : "+salary+"<h1>");
		pw.println("<h1>City : "+city+"<h1>");
		pw.println("<h1>Designation : "+designation+"<h1>");
		pw.println("<h1>Experience : "+experience+"<h1>");
		pw.println("<h1>Joining Date : "+joiningDate+"<h1>");
		
	}
}