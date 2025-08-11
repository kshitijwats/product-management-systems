package com.manage.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.manage.product.Product;
import com.manage.product.ProductDAO;

@WebServlet("/viewProduct")
public class ViewProduct extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int productId = Integer.parseInt(request.getParameter("productid"));
            Product product = ProductDAO.aSingleProduct(productId);
            request.setAttribute("product", product);
            request.getRequestDispatcher("/WEB-INF/jsp/viewProduct.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect("error.jsp");
        }
    }
}
