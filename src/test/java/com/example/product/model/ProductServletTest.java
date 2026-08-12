package com.example.product.model;

import com.example.product.model.Product;
import com.example.product.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServletTest {

    @Mock
    private ProductService productService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private ProductServlet productServlet;

    @BeforeEach
    public void setup() throws ServletException {
        when(request.getParameter("action")).thenReturn("list");
        when(request.getParameter("id")).thenReturn("1");
        when(request.getParameter("name")).thenReturn("Product Name");
        when(request.getParameter("description")).thenReturn("Product Description");
        when(request.getParameter("price")).thenReturn("10.99");
    }

    @Test
    public void testListProducts() throws ServletException, IOException {
        when(productService.findAll()).thenReturn(List.of(new Product()));

        productServlet.doGet(request, response);

        assertEquals("products", request.getAttribute("products"));
    }

    @Test
    public void testListProductsEmpty() throws ServletException, IOException {
        when(productService.findAll()).thenReturn(List.of());

        productServlet.doGet(request, response);

        assertEquals("products", request.getAttribute("products"));
    }

    @Test
    public void testShowCreateForm() throws ServletException, IOException {
        productServlet.doGet(request, response);

        assertEquals("product", request.getAttribute("product"));
    }

    @Test
    public void testShowEditForm() throws ServletException, IOException {
        when(productService.findById(1L)).thenReturn(new Product());

        productServlet.doGet(request, response);

        assertEquals("product", request.getAttribute("product"));
    }

    @Test
    public void testShowEditFormNotFound() throws ServletException, IOException {
        when(productService.findById(1L)).thenReturn(null);

        productServlet.doGet(request, response);

        assertEquals(HttpServletResponse.SC_NOT_FOUND, response.getStatus());
    }

    @Test
    public void testSaveProduct() throws ServletException, IOException {
        productServlet.doPost(request, response);

        assertEquals("UTF-8", request.getCharacterEncoding());
    }

    @Test
    public void testSaveProductInvalidId() throws ServletException, IOException {
        when(request.getParameter("id")).thenReturn("");

        productServlet.doPost(request, response);

        assertEquals("UTF-8", request.getCharacterEncoding());
    }

    @Test
    public void testSaveProductInvalidPrice() throws ServletException, IOException {
        when(request.getParameter("price")).thenReturn("abc");

        assertThrows(NumberFormatException.class, () -> productServlet.doPost(request, response));
    }
}