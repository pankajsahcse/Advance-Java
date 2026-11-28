package com.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.model.User;
import com.service.ProductService;
import com.service.ProductServiceImpl;

@WebServlet("/deleteProduct")
public class DeleteProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Session Authentication
        HttpSession session = request.getSession(false);

        User u = null;

        if (session != null) {
            u = (User) session.getAttribute("user");
        }

        if (u == null) {
            response.sendRedirect("Login.html");
            return;
        }

        
        int pid = Integer.parseInt(request.getParameter("id"));
      
        // Delete Product
        ProductService pservice = new ProductServiceImpl();

        boolean status = pservice.removeProduct(pid);

        if (status) {
            System.out.println("Deleted Successfully");
        } else {
            System.out.println("Product could not be deleted");
        }

        response.sendRedirect("showProduct");
    }
}