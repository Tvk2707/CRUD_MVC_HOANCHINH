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
            <td><label>ID</label></td>
            <td><input type="text" name="id" value="${product.id}"/></td>
            <td>
                <c:if test="${not empty errorMessage}">
                    <p style="color: red">${errorMessage}</p>
                </c:if>
            </td>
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
            <td><label>Category</label></td>
            <td>
                <select name="categoryId">
                    <c:forEach items="${categories}" var="c">
                        <option value="${c.id}" ${c.id == product.category.id ? 'selected' : ''}>
                            ${c.name}
                        </option>
                    </c:forEach>
                </select>
            </td>
        </tr>
        <tr>
            <td><label></label></td>
            <td><input type="submit" value="Save"/></td>
        </tr>
    </table>
</form>
</body>
</html>