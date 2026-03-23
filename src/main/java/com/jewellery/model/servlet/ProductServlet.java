package com.jewellery.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.jewellery.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Gold Necklace", 50000));
        products.add(new Product(2, "Diamond Ring", 75000));
        products.add(new Product(3, "Silver Bracelet", 5000));

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h1>Jewellery Store</h1>");

        for (Product p : products) {
            out.println("<p>" + p.getName() + " - ₹" + p.getPrice() + "</p>");
        }
    }
}