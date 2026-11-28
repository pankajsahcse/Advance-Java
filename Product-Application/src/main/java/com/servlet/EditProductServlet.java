package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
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
			response.sendRedirect("Login.html");
			return;
		}

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		int pid = Integer.parseInt(request.getParameter("id"));

		ProductService pservice = new ProductServiceImpl();

		Product p = pservice.getProductById(pid);

		if (p != null) {

			out.println("<h2>Edit Product</h2>");

			out.println("<form action='updateProduct' method='post'>");

			out.println("<table border='2' cellpadding='10'>");

			// Product ID
			out.println("<tr>" + "<td>Product ID</td>" + "<td><input type='number' name='pid' value='" + p.getPid()
					+ "' readonly></td>" + "</tr>");

			// Product Name
			out.println("<tr>" + "<td>Product Name</td>" + "<td><input type='text' name='pname' value='"
					+ (p.getPname()) + "' readonly></td>" + "</tr>");

			// Quantity
			out.println("<tr>" + "<td>Quantity</td>" + "<td><input type='number' name='qty' value='" + p.getQty()
					+ "' min='0' required></td>" + "</tr>");

			// Price
			out.println("<tr>" + "<td>Price</td>" + "<td><input type='number' name='price' value='" + p.getPrice()
					+ "' min='0' required></td>" + "</tr>");

			// Manufacture Date
			out.println("<tr>" + "<td>Manufacture Date</td>" + "<td><input type='date' name='mfgdate' value='"
					+ p.getMfgdate() + "' required></td>" + "</tr>");

			// Update Button
			out.println("<tr>" + "<td colspan='2' align='center'>" + "<input type='submit' value='Update Product'>"
					+ "</td>" + "</tr>");

			out.println("</table>");

			out.println("</form>");

		} else {
			out.println("<h2>Product Not Found</h2>");
		}
	}
	
	
	
	
	
	
}