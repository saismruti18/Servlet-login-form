package com.sai;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LoginServlet")
public class Login extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        response.setContentType("text/html");

        if(username != null && password != null
                && !username.isEmpty() && !password.isEmpty()) {

            if(role.equals("admin")) {
                response.getWriter().println(
                        "<h2>Welcome Admin " + username + "</h2>" +
                                "<a href='login.html'>Logout</a>"
                );
            }
            else {
                response.getWriter().println(
                        "<h2>Welcome User " + username + "</h2>" +
                                "<a href='login.html'>Logout</a>"
                );
            }

        } else {
            response.getWriter().println(
                    "<h3>Username or Password cannot be empty!</h3>" +
                            "<a href='login.html'>Go Back</a>"
            );
        }
    }
}