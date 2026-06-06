<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add new Product</title>
</head>
<body>
<h3>Add Product</h3>
<form action="${pageContext.request.contextPath}/products/insert" method="post">
    <table>
        <tr>
            <td><label>Id</label></td>
            <td><input type="text" name="id" value="${product.id}"/></td>
        </tr>
        <tr>
            <td><label>Name</label></td>
            <td><input type="text" name="name" value="${product.name}"/></td>
            <td>
                <c:if test="${not empty errorMessage}">
                    <p style="color: red">${errorMessage}</p>
                </c:if>
            </td>
        </tr>
        <tr>
            <td><label>Price</label></td>
            <td><input type="text" name="price" value="${product.price}"/></td>
        </tr>

        <tr>
            <td><label>category_id</label></td>
            <td><input type="text" name="category_id" value="${product.category.name}"/></td>
        </tr>

        <tr>
            <td><label></label></td>
            <td><input type="submit" value="Save"/></td>
        </tr>
    </table>
</form>
</body>
</html>
