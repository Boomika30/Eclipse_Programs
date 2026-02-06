package com.servletdemo;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/welcome")
public class Main extends HttpServlet {
	private static final long serialVersionUID = 1L;

	// This method is invoked by the servlet container when a client sends an HTTP GET request to a specific servlet. 
	// It is used to retrieve data from the server.
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out = resp.getWriter();
		out.println("<h1> WELCOME TO JAVA SERVLET APPLICATION USING GRADLE </h1>");
	}
}
