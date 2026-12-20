package com.pack1;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ms")
public class MainServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String val  = req.getParameter("choice");    
		
		if("Get Factorial".equals(val)) {
			
			RequestDispatcher rd = req.getRequestDispatcher("/fs");
			rd.forward(req, res);
		}
		else{
			req.getRequestDispatcher("/es").forward(req, res);
		}
	}

}
