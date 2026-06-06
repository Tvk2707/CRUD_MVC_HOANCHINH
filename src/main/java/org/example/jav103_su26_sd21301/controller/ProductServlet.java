package org.example.jav103_su26_sd21301.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.jav103_su26_sd21301.entity.Category;
import org.example.jav103_su26_sd21301.entity.Product;
import org.example.jav103_su26_sd21301.service.CategoryService;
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

    private final ProductService productService = new ProductService();
    private final CategoryService categoryService = new CategoryService();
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
        Product product = productService.getProductById(id);
        List<Category> categories = categoryService.getCategories();
        request.setAttribute("product", product);
        request.setAttribute("categories", categories);
        request.getRequestDispatcher("/views/updateProductForm.jsp").forward(request, response);
    }

    private void insertProduct(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Product product = getProductFromForm(request);

        if (product.getName() == null || product.getName().trim().isEmpty()) {
            request.setAttribute("errorMessage", "Name is required!");
            request.setAttribute("product", product);
            showNewForm(request, response);
            return;
        }

        productService.addProduct(product);
        response.sendRedirect(request.getContextPath() + "/products");
    }

    private Product getProductFromForm(HttpServletRequest request) {
        String idParam = request.getParameter("id");
        Long id = (idParam == null || idParam.isEmpty()) ? null : Long.parseLong(idParam);
        String name = request.getParameter("name");
        Double price = Double.parseDouble(request.getParameter("price"));
        long categoryId = Long.parseLong(request.getParameter("categoryId"));

        Category category = categoryService.getCategoryById(categoryId);
        return new Product(id, name, price, category);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Category> categories = categoryService.getCategories();
        request.setAttribute("categories", categories);
        request.getRequestDispatcher("/views/addProductForm.jsp").forward(request, response);
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Product> products = productService.getProducts();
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

    private void updateProduct(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Product product = getProductFromForm(request);
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            request.setAttribute("errorMessage", "Name is required!");
            request.setAttribute("product", product);
            editProduct(request, response);
            return;
        }
        productService.updateProduct(product);
        response.sendRedirect(request.getContextPath() + "/products");
    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response) throws IOException {
        long id = Long.parseLong(request.getParameter("id"));
        productService.deleteProduct(id);
        response.sendRedirect(request.getContextPath() + "/products");
    }
}