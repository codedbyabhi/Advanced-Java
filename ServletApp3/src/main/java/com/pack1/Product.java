package com.pack1;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ProductDetails")
public class Product extends GenericServlet {

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

        String pname = req.getParameter("pname");
        String pid = req.getParameter("pid");
        int quantity = Integer.parseInt(req.getParameter("quantity"));
        double price = Double.parseDouble(req.getParameter("price"));

        if (quantity <= 5) {
            price = price * 1.10;
        }
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        pw.println("<html><body><center>");
        pw.println("<h2>Product Details</h2>");
        pw.println("<p>Product Name: " + pname + "</p>");
        pw.println("<p>Product ID: " + pid + "</p>");
        pw.println("<p>Product Quantity: " + quantity + "</p>");
        pw.println("<p>Product Price: " + price + "</p>");
        pw.println("</center></body></html>");
    }
}