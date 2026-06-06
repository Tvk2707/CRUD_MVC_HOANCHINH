<%--
  Created by IntelliJ IDEA.
  User: ASUS
  Date: 5/20/2026
  Time: 08:30
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
  <title>Students</title>
</head>
<body>
<h2>Students</h2>
<a href="${pageContext.request.contextPath}/students/new">Add</a>
<table border="1">
  <tr>
    <th>Id</th>
    <th>Name</th>
    <th>Price</th>
    <th>Category</th>
    <th>Actions</th>
  </tr>
  <c:forEach var="tempProduct" items="${students}">
    <tr>
      <td>${tempProduct.id}</td>
      <td>${tempProduct.name}</td>
      <td>${tempProduct.price}</td>
      <td>${tempProduct.category}</td>

      <td>
        <a href="${pageContext.request.contextPath}/products/edit?id=${tempProduct.id}">Edit</a>
        <a href="${pageContext.request.contextPath}/products/delete?id=${tempProduct.id}">Delete</a>
      </td>
    </tr>
  </c:forEach>
</table>

</body>
</html>
