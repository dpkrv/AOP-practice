package ru.synergy.academy.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import ru.synergy.academy.model.Cart;
import ru.synergy.academy.model.Product;

import java.io.IOException;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String productId = req.getParameter("productId");
        String productName = req.getParameter("productName");

        Product product = new Product(productId, productName);
        cart.addProduct(product);  // ← логируется и транзакция

        resp.sendRedirect("cart.jsp");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart != null) {
            String productId = req.getPathInfo().substring(1); // /cart/123
            cart.removeProduct(productId);  // ← логируется и транзакция
        }
        resp.setStatus(HttpServletResponse.SC_OK);
    }
}