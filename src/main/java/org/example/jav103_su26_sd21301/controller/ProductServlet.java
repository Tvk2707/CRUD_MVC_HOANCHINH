package org.example.jav103_su26_sd21301.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.jav103_su26_sd21301.entity.Product;
import org.example.jav103_su26_sd21301.service.ProductService;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductServlet", value = {
        "/products",
        "/products/new",
        "/products/insert",
        "/products/delete",
        "/products/edit",
        "/products/update"
})
public class ProductServlet extends HttpServlet {

    private final ProductService service = new ProductService();
    private String path;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        path = request.getServletPath();
        switch (path) {
            case "/products":
                listProducts(request, response);
                break;
            case "/products/new":
                showNewForm(request, response);
                break;
            case "/products/delete":
                deleteProduct(request, response);
                break;
            case "/products/edit":
                editProduct(request, response);
                break;
        }
    }

    private void editProduct(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Product product = service.getProductById(id);
        request.setAttribute("product", product);
        request.getRequestDispatcher("/views/updateProductForm.jsp").forward(request, response);
    }

    private void insertProduct(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Product product = getProductFromForm(request);

        if (product.getName() == null || product.getName().trim().isEmpty()) {
            request.setAttribute("errorMessage", "Name is required!");
            request.setAttribute("product", product);
            request.getRequestDispatcher("/views/addProductForm.jsp").forward(request, response);
            return;
        }

        service.addProduct(product);
        response.sendRedirect(request.getContextPath() + "/products");
    }

    private Product getProductFromForm(HttpServletRequest request) {
        Long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        Double price = Double.parseDouble(request.getParameter("price"));
        return new Product(id, name, price);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/views/addProductForm.jsp").forward(request, response);
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Product> products = service.getProducts();
        request.setAttribute("products", products);
        request.getRequestDispatcher("/views/ProductList.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        path = request.getServletPath();
        switch (path) {
            case "/products/insert":
                insertProduct(request, response);
                break;
            case "/products/update":
                updateProduct(request, response);
                break;
        }
    }

    private void updateProduct(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Product product = getProductFromForm(request);
        service.updateProduct(product);
        response.sendRedirect(request.getContextPath() + "/products");
    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response) throws IOException {
        long id = Long.parseLong(request.getParameter("id"));
        service.deleteProduct(id);
        response.sendRedirect(request.getContextPath() + "/products");
    }
}
