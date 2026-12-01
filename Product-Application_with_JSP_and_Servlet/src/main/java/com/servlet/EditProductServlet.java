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

import com.model.Product;
import com.model.User;
import com.service.ProductService;
import com.service.ProductServiceImpl;

@WebServlet("/editProduct")
public class EditProductServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		User u = null;

		if (session != null) {
			u = (User) session.getAttribute("user");
		}

		if (u == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		int pid = Integer.parseInt(request.getParameter("id"));

		ProductService pservice = new ProductServiceImpl();

		Product p = pservice.getProductById(pid);

		if (p != null) {
			
			request.setAttribute("prod", p);
			RequestDispatcher rd=request.getRequestDispatcher("editproduct.jsp");
			rd.forward(request, response);

		} else {
			out.println("<h2>Product Not Found</h2>");
		}
	}

}