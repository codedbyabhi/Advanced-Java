package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/rrs")
public class RectangleResultServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
	
		String name = req.getParameter("name");
		int length = Integer.parseInt(req.getParameter("length"));
		int width = Integer.parseInt(req.getParameter("width"));
		
		int area = length*width;
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		pw.println("<h1> Rectangle Details</h1>");
		pw.println("<p>Owner Name : "+name+"</p>");
		pw.println("<p>Area : "+area+"</p>");
		
	}

}
