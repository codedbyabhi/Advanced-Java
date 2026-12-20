package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/StudentRegistration")
public class StudentRegistration extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String name = req.getParameter("sname");
		String age = req.getParameter("sage");
		String email = req.getParameter("email");
		String gender = req.getParameter("gender");
		String course = req.getParameter("course");
		String studymode = req.getParameter("mode");
		String city = req.getParameter("city");
		
		System.out.println(name);
		System.out.println(age);
		System.out.println(email);
		System.out.println(gender);
		System.out.println(course);
		System.out.println(studymode);
		System.out.println(city);
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		
		pw.println("<h1>Student Details</h1>");
		pw.println("<p>👤 Name : "+name+"</p>");		
		pw.println("<p>🗓️ Age : "+age+"</p>");		
		pw.println("<p>✉️ Email ID : "+email+"</p>");		
		pw.println("<p>🏳️‍🌈 Gender : "+gender+"</p>");		
		pw.println("<p>📖 Course : "+course+"</p>");		
		pw.println("<p>💻 Study Mode : "+studymode+"</p>");		
		pw.println("<p>📍 City : "+city+"</p>");
		pw.println("<p>🏆 Registration Successful</p>");
		
	}
}
