<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>

        <c:choose>

            <c:when test="${empty product.id}">
                Add Product
            </c:when>

            <c:otherwise>
                Edit Product
            </c:otherwise>

        </c:choose>

    </title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="container">

    <h1>

        <c:choose>

            <c:when test="${empty product.id}">
                Add Product
            </c:when>

            <c:otherwise>
                Edit Product
            </c:otherwise>

        </c:choose>

    </h1>

    <c:if test="${not empty error}">

        <div class="error">

            <c:out value="${error}"/>

        </div>

    </c:if>

    <form method="post"
          action="${pageContext.request.contextPath}/products">

        <input type="hidden"
               name="action"
               value="save">

        <input type="hidden"
               name="id"
               value="<c:out value='${product.id}'/>">

        <div class="form-group">

            <label for="name">
                Name
            </label>

            <input type="text"
                   id="name"
                   name="name"
                   required
                   maxlength="100"
                   value="<c:out value='${product.name}'/>">

        </div>

        <div class="form-group">

            <label for="description">
                Description
            </label>

            <textarea
                    id="description"
                    name="description"
                    rows="5"
                    maxlength="500"><c:out value="${product.description}"/></textarea>

        </div>

        <div class="form-group">

            <label for="price">
                Price
            </label>

            <input type="number"
                   id="price"
                   name="price"
                   required
                   min="0"
                   step="0.01"
                   value="<c:out value='${product.price}'/>">

        </div>

        <div class="form-actions">

            <button type="submit"
                    class="button">
                Save
            </button>

            <a class="button secondary"
               href="${pageContext.request.contextPath}/products">
                Cancel
            </a>

        </div>

    </form>

</div>

</body>

</html>