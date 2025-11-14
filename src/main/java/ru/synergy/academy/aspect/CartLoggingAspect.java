package ru.synergy.academy.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
public class CartLoggingAspect {

    @Before("execution(* ru.synergy.academy.model.Cart.addProduct(..)) && args(product)")
    public void logAdd(JoinPoint jp, ru.synergy.academy.model.Product product) {
        String user = getCurrentUser();
        System.out.println("[LOG] Пользователь '" + user + "' добавляет товар: " + product);
    }

    @Before("execution(* ru.synergy.academy.model.Cart.removeProduct(..)) && args(productId)")
    public void logRemove(JoinPoint jp, String productId) {
        String user = getCurrentUser();
        System.out.println("[LOG] Пользователь '" + user + "' удаляет товар ID: " + productId);
    }

    private String getCurrentUser() {
        try {
            HttpServletRequest req = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            return req.getRemoteUser() != null ? req.getRemoteUser() : req.getRemoteAddr();
        } catch (Exception e) {
            return "unknown";
        }
    }
}