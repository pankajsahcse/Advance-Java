package com.servlet;

import java.io.IOException;
import java.time.LocalDate;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.model.Product;
import com.service.ProductService;
import com.service.ProductServiceImpl;

@WebServlet("/addProduct")
public class AddProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String pname = request.getParameter("pname");
		int qty = Integer.parseInt(request.getParameter("qty"));
		Double price = Double.parseDouble(request.getParameter("price"));
		String date = request.getParameter("mfgdate");
		
		System.out.println(date);

		LocalDate dt = LocalDate.parse(date);

		ProductService pservice = new ProductServiceImpl();

		Product p = new Product();

		p.setPname(pname);
		p.setQty(qty);
		p.setPrice(price);
		p.setMfgdate(dt);
		
		Boolean  status = pservice.addProduct(p);
		
		if(status) {
			System.out.println("Added Successfully");
			
			RequestDispatcher rd = request.getRequestDispatcher("showProduct");
			rd.forward(request, response);
			
		}else {
			System.out.println("Something Went wrong on server");
			RequestDispatcher rd = request.getRequestDispatcher("addProduct.html");
			rd.include(request, response);
		}
		
	}

}
