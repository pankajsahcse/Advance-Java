package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.model.Product;
import com.service.ProductService;
import com.service.ProductServiceImpl;

@WebServlet("/showProduct")
public class ProductServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<h1>ShowProduct servlet</h1>");

		ProductService pservice = new ProductServiceImpl();

		List<Product> product = pservice.getAllProduct();

		if (product != null) {
			out.println(
					"<table border='2'><tr> <th>ID</th> <th>Product-Name</th> <th>Quantity</th> <th>Price</th> <th>Manufacture Date</th>  <th>Actions</th> </tr> ");

			for (Product p : product) {
				out.println(" <tr>  <td>" + p.getPid() + "</td> <td> " + p.getPname() + "</td> <td>" + p.getQty()
						+ "</td> <td>" + p.getPrice() + "</td>  < <th> " + p.getMfgdate()
						+ " </th>  <th> <a href = 'editProduct?id=" + p.getPid()
						+ "' >Edit // </a> <a href='deleteProduct?id=" + p.getPid() + "' >Delete</a> </th> </tr>");
			}

			out.println("</table>");
		}

		out.println("<a href ='addProduct.html' >Add Product</a>");

	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		doPost(req, resp);
	}

}
