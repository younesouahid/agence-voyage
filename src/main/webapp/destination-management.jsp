<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Management</title>
</head>
<body>

<h2>User Management</h2>



<c:if test="${empty destinations}">
    <p>No destinations available.</p>
</c:if>

<c:if test="${not empty destinations}">
    <table border="1" cellpadding="8">
        <tr>
            <th>ID</th>
            <th>Country</th>
            <th>City</th>
            <th>Description</th>
        </tr>

        <c:forEach items="${destinations}" var="destination">
    <tr>
        <td>${destination.getId()}</td>
        <td>${destination.getCountry()}</td>
        <td>${destination.getCity()}</td>
        <td>${destination.getDescription()}</td>

        <!-- DELETE -->
        <td>
            <form action="<c:url value='/destination-management' />" method="post" style="display:inline;">
                <input type="hidden" name="_method" value="DELETE">
                <input type="hidden" name="id" value="${destination.getId()}">
                <button type="submit">Delete</button>
            </form>
        </td>

        <!-- DETAILS -->
        <td>
            <c:url var="detailsUrl" value="/destination/details">
                <c:param name="id" value="${destination.getId()}" />
            </c:url>
            <a href="${detailsUrl}">Details</a>
        </td>
    </tr>
</c:forEach>

    </table>
</c:if>


<c:url var="detailsUrl2" value="/destination-management"></c:url>

<form action="${detailsUrl2}" method="post">

    <h3>Add New destination</h3>
    <label for="country">Country</label>
    <input type="text" id="country" name="country" required><br><br>
    
    <label for="city">City</label>
    <input type="text" id="city" name="city" required><br><br>
    
    <label for="description">Description:</label>
    <input type="text" id="description" name="description" required><br><br>
    
    <input type="submit" value="Add Destination">
    
</form>

</body>
</html>