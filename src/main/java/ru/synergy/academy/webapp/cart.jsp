<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head><title>Корзина</title></head>
<body>
<h2>Корзина покупок</h2>

<form action="cart" method="post">
    ID: <input name="productId" required><br>
    Название: <input name="productName" required><br>
    <button>Добавить</button>
</form>

<hr>

<c:forEach var="p" items="${sessionScope.cart.products}">
    <p>${p.name} (ID: ${p.id})
        <a href="#" onclick="deleteItem('${p.id}')">Удалить</a>
    </p>
</c:forEach>

<script>
    function deleteItem(id) {
        fetch('cart/' + id, { method: 'DELETE' })
            .then(() => location.reload());
    }
</script>
</body>
</html>