package com.manage.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.manage.product.ProductDAO;

@WebServlet("/updateProduct")
public class UpdateProduct extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int productId = Integer.parseInt(request.getParameter("productId"));
            String newName = request.getParameter("newName");
            String newType = request.getParameter("newType");
            String newBrand = request.getParameter("newBrand");
            String newPlace = request.getParameter("newPlace");
            String warrantyStr = request.getParameter("newWarranty");
            String priceStr = request.getParameter("newPrice");

            int newWarranty = (warrantyStr != null && !warrantyStr.trim().isEmpty()) 
                              ? Integer.parseInt(warrantyStr) : 0;
            double newPrice = (priceStr != null && !priceStr.trim().isEmpty()) 
                              ? Double.parseDouble(priceStr) : 0.0;

            if (ProductDAO.inProductExists(productId)) {
                boolean success = ProductDAO.updateProduct(productId, newName, newType, newBrand, newPlace, newPrice, newWarranty);

                if (success) {
                    response.sendRedirect("success.jsp");
                } else {
                    response.sendRedirect("error.jsp");
                }
            } else {
                response.sendRedirect("productNotFound.jsp");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("error.jsp");
        }
    }
}
