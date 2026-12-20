package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/irs")
public class InterestResultServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

		String name = req.getParameter("cname");
		double amount = Double.parseDouble(req.getParameter("pamount"));
		double intrest = Double.parseDouble(req.getParameter("intrest"));
		double time = Double.parseDouble(req.getParameter("time"));
		
		double simpleInterest = (amount*intrest*time)/100; 
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		pw.println("<h1>Interest Details</h1>");
		pw.println("<p> Customer Name :"+name+"<br><br>");
		pw.println("<p> Simple Interest :"+simpleInterest+"<br><br>");
		
				
	}
}
