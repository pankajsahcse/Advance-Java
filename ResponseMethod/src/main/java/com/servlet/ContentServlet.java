package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/setContent")
public class ContentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		
		out.println("<h1> Hello ✌️ This is SetContentType Example </h1>");
		out.println("<h3> By the charset=UTF-8 you will se emoji otherwise something diff </h1>");
		
		out.println("<a href='index.html'>Click Here to go Back! </a>");
		
		
	}




}
