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

@WebServlet("/updateProduct")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int pid = Integer.parseInt(request.getParameter("pid"));
		String pname = request.getParameter("pname");
		int qty = Integer.parseInt(request.getParameter("qty"));
		Double price = Double.parseDouble(request.getParameter("price"));
		String date = request.getParameter("mfgdate");
		
		System.out.println(date);

		LocalDate dt = LocalDate.parse(date);

		ProductService pservice = new ProductServiceImpl();

		Product p = new Product();

		p.setPid(pid);
		p.setPname(pname);
		p.setQty(qty);
		p.setPrice(price);
		p.setMfgdate(dt);

		Boolean updated = pservice.updateProdcut(p);
		
		if(updated) {
			System.out.println("Data Updated");
			RequestDispatcher rd = request.getRequestDispatcher("showProduct");
			rd.forward(request, response);
		}else {
			System.out.println("Data not updated");
		}

	}

}
