package com.manage.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.manage.product.Product;
import com.manage.product.ProductDAO;

@WebServlet("/addProduct")
public class AddProduct extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String name = request.getParameter("productName");
            String type = request.getParameter("productType");
            String brand = request.getParameter("productBrand");
            String place = request.getParameter("productPlace");
            String warrantyStr = request.getParameter("productWarranty");
            String priceStr = request.getParameter("productPrice");

            int warranty = (warrantyStr != null && !warrantyStr.trim().isEmpty()) 
                           ? Integer.parseInt(warrantyStr) : 0;
            double price = (priceStr != null && !priceStr.trim().isEmpty()) 
                           ? Double.parseDouble(priceStr) : 0.0;

            Product product = new Product(name, type, brand, place, price, warranty);
            boolean success = ProductDAO.insertProductToDB(product);

            if (success) {
                response.sendRedirect("success.jsp");
            } else {
                response.sendRedirect("error.jsp");
            }
        } catch (Exception e) {
            throw new ServletException("Error adding product", e);
        }
    }
}
