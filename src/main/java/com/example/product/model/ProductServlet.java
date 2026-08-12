package com.example.product.model;

/**
 * Migrated to Java 21 by Java Migration Accelerator
 * Original location: ProductServlet.java
 * Package: com.example.product.model
 */


import com.example.product.model.Product;
import com.example.product.service.ProductService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(
        name = "ProductServlet",
        urlPatterns = "/products"
)
public class ProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ProductService productService;

    @Override
    public void init() throws ServletException {

        productService =
                new ProductService();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action =
                request.getParameter("action");

        if ("new".equals(action)) {

            showCreateForm(
                    request,
                    response
            );

        } else if ("edit".equals(action)) {

            showEditForm(
                    request,
                    response
            );

        } else if ("delete".equals(action)) {

            deleteProduct(
                    request,
                    response
            );

        } else {

            listProducts(
                    request,
                    response
            );
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding(
                "UTF-8"
        );

        String action =
                request.getParameter("action");

        if ("save".equals(action)) {

            saveProduct(
                    request,
                    response
            );

        } else {

            response.sendRedirect(
                    request.getContextPath()
                            + "/products"
            );
        }
    }

    private void listProducts(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "products",
                productService.findAll()
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/product-list.jsp"
        ).forward(
                request,
                response
        );
    }

    private void showCreateForm(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "product",
                new Product()
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/product-form.jsp"
        ).forward(
                request,
                response
        );
    }

    private void showEditForm(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Long id = parseId(request);

        if (id == null) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/products"
            );

            return;
        }

        Product product =
                productService.findById(id);

        if (product == null) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Product not found"
            );

            return;
        }

        request.setAttribute(
                "product",
                product
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/product-form.jsp"
        ).forward(
                request,
                response
        );
    }

    private void saveProduct(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Product product =
                new Product();

        try {

            String idValue =
                    request.getParameter("id");

            if (idValue != null &&
                    idValue.trim().length() > 0) {

                product.setId(
                        Long.valueOf(idValue)
                );
            }

            product.setName(
                    request.getParameter("name")
            );

            product.setDescription(
                    request.getParameter(
                            "description"
                    )
            );

            product.setPrice(
                    Double.parseDouble(
                            request.getParameter(
                                    "price"
                            )
                    )
            );

            productService.save(product);

            response.sendRedirect(
                    request.getContextPath()
                            + "/products"
            );

        } catch (NumberFormatException e) {

            request.setAttribute(
                    "error",
                    "Price must be a valid number."
            );

            request.setAttribute(
                    "product",
                    product
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/product-form.jsp"
            ).forward(
                    request,
                    response
            );

        } catch (IllegalArgumentException e) {

            request.setAttribute(
                    "error",
                    e.getMessage()
            );

            request.setAttribute(
                    "product",
                    product
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/product-form.jsp"
            ).forward(
                    request,
                    response
            );
        }
    }

    private void deleteProduct(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        Long id = parseId(request);

        if (id != null) {
            productService.delete(id);
        }

        response.sendRedirect(
                request.getContextPath()
                        + "/products"
        );
    }

    private Long parseId(
            HttpServletRequest request) {

        String idValue =
                request.getParameter("id");

        if (idValue == null ||
                idValue.trim().length() == 0) {

            return null;
        }

        try {

            return Long.valueOf(idValue);

        } catch (NumberFormatException e) {

            return null;
        }
    }
}