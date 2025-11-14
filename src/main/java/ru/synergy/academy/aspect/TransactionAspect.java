package ru.synergy.academy.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class TransactionAspect {

    private final ThreadLocal<CartBackup> backup = new ThreadLocal<>();

    @Around("execution(* ru.synergy.academy.model.Cart.addProduct(..)) || " +
            "execution(* ru.synergy.academy.model.Cart.removeProduct(..))")
    public Object manageTransaction(ProceedingJoinPoint pjp) throws Throwable {
        Cart cart = (Cart) pjp.getTarget();
        backup.set(new CartBackup(cart));

        try {
            Object result = pjp.proceed();
            backup.remove();
            return result;
        } catch (Throwable ex) {
            rollback(cart);
            throw ex;
        }
    }

    private void rollback(Cart cart) {
        CartBackup b = backup.get();
        if (b != null) {
            cart.getClass().getDeclaredField("products").setAccessible(true);
            try {
                cart.getClass().getDeclaredField("products").set(cart, b.products);
            } catch (Exception ignored) {}
            backup.remove();
        }
    }

    private static class CartBackup {
        final java.util.List<ru.synergy.academy.model.Product> products;
        CartBackup(Cart cart) {
            this.products = new java.util.ArrayList<>(cart.getProducts());
        }
    }
}