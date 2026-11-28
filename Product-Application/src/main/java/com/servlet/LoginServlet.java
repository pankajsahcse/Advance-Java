package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.model.User;
import com.service.LoginService;
import com.service.LoginServiceImpl;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		PrintWriter out = response.getWriter();
		
		String username = request.getParameter("uname");
		String password = request.getParameter("passwd");

		LoginService lservice = new LoginServiceImpl();

		User u = lservice.validateUser(username, password);
		
			
		if(u != null) {
			
			// Http Session Create 			
			HttpSession session = request.getSession();
			
			session.setAttribute("user", u);
			
			System.out.println("Success login in Loginn Servlet");
				
			RequestDispatcher rd = request.getRequestDispatcher("showProduct");
			rd.forward(request, response);
			
		}else {
			out.println("<h1>Wrong Crendential Plz enter Correct Username and Password</h1>");
			RequestDispatcher rd = request.getRequestDispatcher("Login.html");
			rd.include(request, response);
		}

		
	}

}
