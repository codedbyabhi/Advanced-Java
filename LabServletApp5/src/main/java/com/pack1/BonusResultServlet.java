package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/brs")
public class BonusResultServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String id = req.getParameter("id");
		int salary = Integer.parseInt(req.getParameter("salary"));
		int bonusPer = Integer.parseInt(req.getParameter("bonus"));
		
		int bonus = salary*bonusPer/100;
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		pw.println("<center><h1>Employee Bonus Details</h1><br><br>");
		pw.println("<p>Employee Name : "+name+"<p><br><br>");
		pw.println("<p>Employee ID : "+id+"<p><br><br>");
		pw.println("<p>Bonus Amount : "+bonus+"<p><br><br>");
		
	}

}
