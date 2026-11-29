package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/setHeaderloc")
public class HeaderServlet3 extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		
		out.println("<h1> Hi.. This is setHeader - go the another site by location attribute </h1>");
		
		response.setStatus(302);
		response.setHeader("location", "http://youtube.com");
		
		out.println("<a href='index.html'>Click Here to go Back! </a>");
	}

}
