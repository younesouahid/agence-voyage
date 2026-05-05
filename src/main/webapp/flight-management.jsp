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



<c:if test="${empty flights}">
    <p>No destinations available.</p>
</c:if>

<c:if test="${not empty flights}">
    <table border="1" cellpadding="8">
        <tr>
            <th>ID</th>
            <th>Departure Destination</th>
            <th>Arrival Destination</th>
            <th>Departure Date</th>
            <th>Return Date</th>
            <th>Price</th>
            <th>Available Seats</th>
        </tr>

        <c:forEach items="${flights}" var="flight">
    <tr>
        <td>${flight.getId()}</td>
        <td>
             <p>${flight.getDepartureDestination().getCountry()} - </p>
             <p>${flight.getDepartureDestination().getCity()}</p>
        </td>
        
        <td>
            <p>${flight.getArrivalDestination().getCountry()} - </p>
            <p>${flight.getArrivalDestination().getCity()}</p>
        </td>
        <td>${flight.getDepartureDate()}</td>
        <td>${flight.getReturnDate()}</td>
        <td>${flight.getPrice()}</td>
        <td>${flight.getAvailableSeats()}</td>

        <!-- DELETE -->
        <td>
            <form action="<c:url value='/flight-management' />" method="post" style="display:inline;">
                <input type="hidden" name="_method" value="DELETE">
                <input type="hidden" name="id" value="${flight.getId()}">
                <button type="submit">Delete</button>
            </form>
        </td>

        <!-- DETAILS -->
        <td>
            <c:url var="detailsUrl" value="/flight/details">
                <c:param name="id" value="${flight.getId()}" />
            </c:url>
            <a href="${detailsUrl}">Details</a>
        </td>
        
    </tr>
</c:forEach>

    </table>
</c:if>


<c:url var="detailsUrl2" value="/flight-management"></c:url>

<form action="${detailsUrl2}" method="post">

    <!-- Flight ID (hidden) -->
    <input type="hidden" name="id" value="${flight.id}">

    <!-- Departure Destination -->
    <label>Departure Destination</label>
    <select name="departureId" required>
    <c:forEach items="${destinations}" var="destination">
        <option value="${destination.getId() }">${destination.getCountry()} - ${destination.getCity()}</option>
    </c:forEach>
    </select>

    <br><br>

    <!-- Arrival Destination -->
    <label>Arrival Destination</label>
    <select name="arrivalId" required>
        <c:forEach items="${destinations}" var="destination">
          <option value="${destination.getId() }">${destination.getCountry()} - ${destination.getCity()}</option>
       </c:forEach>
    </select>

    <br><br>

    <!-- Departure Time -->
    <label>Departure Date & Time</label>
    <input type="datetime-local" name="departureTime" required>

    <br><br>

    <!-- Arrival / Return Time -->
    <label>Arrival / Return Date & Time</label>
    <input type="datetime-local" name="arrivalTime">

    <br><br>

    <!-- Price -->
    <label>Price</label>
    <input type="number" name="price" step="0.01" min="0.01" required>

    <br><br>

    <!-- Available Seats -->
    <label>Available Seats</label>
    <input type="number" name="availableSeats" min="0" required>

    <br><br>

    <!-- Image URL -->
    <label>Image URL</label>
    <input type="text" name="imageUrl">

    <br><br>

    <button type="submit">Update Flight</button>

</form>


</body>
</html>