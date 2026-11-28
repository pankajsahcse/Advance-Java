package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.service.ProductService;
import com.service.ProductServiceImpl;

@WebServlet("/deleteProduct")
public class DeleteProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		int pid = Integer.parseInt(request.getParameter("id"));

		ProductService pservice = new ProductServiceImpl();

		boolean status = pservice.removeProduct(pid);
		
		if(status) {
			System.out.println("Delete Successfully");
			RequestDispatcher rd = request.getRequestDispatcher("showProduct");
			rd.forward(request, response);
		}else {
			System.out.println("Something went wrong on server");		
		}

	}

}
