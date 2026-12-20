package com.pack1;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/Login")
public class User extends GenericServlet {

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        

        String username = req.getParameter("uname");
        String password = req.getParameter("pwd");

        String expectedName = "Abhi";
        String expectedPass = "java is awesome";

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();
        
        pw.println("<html><body><center>");
        if (expectedName.equals(username) && expectedPass.equals(password)) {
            pw.println("<h2>" + username + "</h2>");
            pw.println("<h3>You did the Task</h3>");
        } else {
            pw.println("<h2>welcome</h2>");
            pw.println("<h3>Invalid Credentials</h3>");
        }
        pw.println("</center></body></html>");
    }
}