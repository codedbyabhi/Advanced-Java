package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/fs")
public class FirstServlet extends GenericServlet{
    public void service(ServletRequest req, ServletResponse res)throws ServletException, IOException{
    	
        String name = req.getParameter("uname");
        String mail = req.getParameter("umail");

        System.out.println("User Name : " + name);
        System.out.println("Mail ID : " + mail);

        PrintWriter pw = res.getWriter();
        res.setContentType("text/html");
        
        pw.println("<h1>User Name : " + name + "</h1>");
        pw.println("<h1>Mail ID : " + mail + "</h1>");
    }
}