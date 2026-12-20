package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/es")
public class EvenServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();

		String number = req.getParameter("number");

		try {
			int num = Integer.parseInt(number.trim());
			String result = (num % 2 == 0) ? "Even Number" : "Odd Number";
			pw.println("<center><h1>" + result + "</h1></center><br>");
		} 
		catch (NumberFormatException e) {
			pw.println("<center><h3>Invalid number format.</h3></center>");
		}

		req.getRequestDispatcher("/index.html").include(req, res);
	}
}