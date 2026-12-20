package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/Data")
public class StudentData extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

		String name = req.getParameter("sname");
		int sub1 = Integer.parseInt(req.getParameter("sub1"));
		int sub2 = Integer.parseInt(req.getParameter("sub2"));
		int sub3 = Integer.parseInt(req.getParameter("sub3"));

//		System.out.println(name);
//		System.out.println(sub1);
//		System.out.println(sub2);
//		System.out.println(sub3);

		double average = (sub1 + sub2 + sub3) / 3.0;
		String grade;
		if (average >= 90 || average <= 100) {
			grade = "A grade";
		} else if (average >= 65 || average < 89) {
			grade = "B grade";
		} else if (average >= 35 || average < 64) {
			grade = "C grade";
		} else {
			grade = "F grade";
		}

		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();

		pw.println("<h1>Student Data<h1>");
		pw.println("<p>Student Name is : " + name + "</p>");
		pw.println("<p>Student Average after calculating</p>");
		pw.println("<p>Subject 1 : " + sub1 + " </p>");
		pw.println("<p>Subject 2 : " + sub2 + " </p>");
		pw.println("<p>Subject 3 : " + sub3 + " </p>");
		pw.println("<p>Average :" + String.format("%.2f", average) + "</p>");
		pw.println("<p>Grade : " + grade + "</p>");

	}
}
