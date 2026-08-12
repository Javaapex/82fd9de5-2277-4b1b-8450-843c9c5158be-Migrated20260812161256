<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Products</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="container">

    <div class="header">

        <h1>Product Management</h1>

        <a class="button"
           href="${pageContext.request.contextPath}/products?action=new">
            Add Product
        </a>

    </div>

    <table>

        <thead>

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Description</th>
            <th>Price</th>
            <th>Actions</th>
        </tr>

        </thead>

        <tbody>

        <c:choose>

            <c:when test="${empty products}">

                <tr>

                    <td colspan="5" class="empty">
                        No products found.
                    </td>

                </tr>

            </c:when>

            <c:otherwise>

                <c:forEach
                        var="product"
                        items="${products}">

                    <tr>

                        <td>
                            <c:out value="${product.id}"/>
                        </td>

                        <td>
                            <c:out value="${product.name}"/>
                        </td>

                        <td>
                            <c:out value="${product.description}"/>
                        </td>

                        <td>
                            $<c:out value="${product.price}"/>
                        </td>

                        <td>

                            <a href="${pageContext.request.contextPath}/products?action=edit&amp;id=${product.id}">
                                Edit
                            </a>

                            |

                            <a href="${pageContext.request.contextPath}/products?action=delete&amp;id=${product.id}"
                               onclick="return confirm('Delete this product?');">
                                Delete
                            </a>

                        </td>

                    </tr>

                </c:forEach>

            </c:otherwise>

        </c:choose>

        </tbody>

    </table>

</div>

</body>

</html>