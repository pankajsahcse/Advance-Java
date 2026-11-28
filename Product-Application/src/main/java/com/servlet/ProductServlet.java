package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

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

@WebServlet("/showProduct")
public class ProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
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

        out.println("<h1>Show Product Servlet</h1>");

        ProductService pservice = new ProductServiceImpl();

        List<Product> products = pservice.getAllProduct();

        if (products != null && !products.isEmpty()) {

            out.println("<table border='2' cellpadding='10'>");

            out.println("<tr>"
                    + "<th>ID</th>"
                    + "<th>Product Name</th>"
                    + "<th>Quantity</th>"
                    + "<th>Price</th>"
                    + "<th>Manufacture Date</th>"
                    + "<th>Actions</th>"
                    + "</tr>");

            for (Product p : products) {

                out.println("<tr>"
                        + "<td>" + p.getPid() + "</td>"
                        + "<td>" + p.getPname() + "</td>"
                        + "<td>" + p.getQty() + "</td>"
                        + "<td>" + p.getPrice() + "</td>"
                        + "<td>" + p.getMfgdate() + "</td>"
                        + "<td>"
                        + "<a href='editProduct?id=" + p.getPid() + "'>Edit</a> | "
                        + "<a href='deleteProduct?id=" + p.getPid() + "'>Delete</a>"
                        + "</td>"
                        + "</tr>");
            }

            out.println("</table>");

        } else {
            out.println("<h3>No Products Found</h3>");
        }

        out.println("<br>");
        out.println("<a href='addProduct.html'>Add Product</a>");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        doPost(req, resp);
    }
}