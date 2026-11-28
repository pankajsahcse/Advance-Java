package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cookie")
public class CookieServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String btn = request.getParameter("btn");

		switch (btn) {

		case "add" -> {
			String name = request.getParameter("name");
			String value = request.getParameter("value");

			Cookie c = new Cookie(name, value);

			response.addCookie(c);
			out.println("Cookie Add ho gyi");
		}
		case "view" -> {
			boolean flag = false;
			Cookie[] coo = request.getCookies();
			String name = request.getParameter("name");
			for (Cookie c : coo) {
				if (c.getName().equals(name)) {
					flag = true;
					out.println(c.getName() + " 💕 " + c.getValue());
					break;
				}
			}
			if(!flag) {
				out.println("There is no cookie associated with this name");				
			}
		}

		case "delete" -> {
			Cookie[] coo = request.getCookies();
			String name = request.getParameter("name");
			boolean flag = false;
			for (Cookie c : coo) {
				if (c.getName().equals(name)) {
					c.setMaxAge(0);
					response.addCookie(c);
					flag = true;
					out.println("Cookie delete ho gyi");
					break;
				}
			}

			if (!flag) { // flag==false
				out.println("<h3>Cookie not found</h3>   ");
			}

		}

		case "showAll" -> {
			Cookie[] coo = request.getCookies();
			for (Cookie c : coo) {
				out.println(c.getName() + " => " + c.getValue());
			}
		}

		}

	}

}
