<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Update Product</title>
</head>
<body>
<h3>Update Product</h3>
<form action="${pageContext.request.contextPath}/products/update" method="post">
    <table>
        <tr>
            <td><label>Id</label></td>
            <td><input type="text" name="id" value="${product.id}" readonly/></td>
        </tr>
        <tr>
            <td><label>Name</label></td>
            <td><input type="text" name="name" value="${product.name}"/></td>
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