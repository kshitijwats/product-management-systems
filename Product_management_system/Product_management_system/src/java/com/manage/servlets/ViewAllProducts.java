package com.manage.servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.manage.product.Product;
import com.manage.product.ProductDAO;

@WebServlet("/viewAllProducts")
public class ViewAllProducts extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Product> productList = ProductDAO.getAllProducts();
        request.setAttribute("productList", productList);
        request.getRequestDispatcher("showInventory.jsp").forward(request, response);
    }
}
