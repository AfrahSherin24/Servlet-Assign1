package com.demo;


import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");

        String name = request.getParameter("studentName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String course = request.getParameter("course");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h2>Registration Successful!</h2>");

        out.println("<h3>Student Details</h3>");

        out.println("Student Name: " + name + "<br>");
        out.println("Email: " + email + "<br>");
        out.println("Phone Number: " + phone + "<br>");
        out.println("Course: " + course + "<br>");

        out.println("</body></html>");
    }
}
