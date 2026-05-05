<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Flight Details</title>
<style>
    body {
        font-family: Arial, sans-serif;
        margin: 20px;
        padding: 20px;
    }
    
    h2 {
        color: #333;
        margin-bottom: 20px;
    }
    
    form {
        max-width: 600px;
    }
    
    label {
        display: block;
        font-weight: bold;
        margin-bottom: 5px;
        color: #555;
    }
    
    select, input[type="text"], input[type="number"], input[type="datetime-local"] {
        width: 100%;
        padding: 10px;
        font-size: 16px;
        border: 1px solid #ccc;
        border-radius: 4px;
        box-sizing: border-box;
        margin-bottom: 15px;
    }
    
    select {
        height: auto;
        min-height: 40px;
        cursor: pointer;
        background-color: white;
    }
    
    select option {
        padding: 10px;
        font-size: 16px;
    }
    
    button[type="submit"] {
        background-color: #4CAF50;
        color: white;
        padding: 12px 30px;
        font-size: 16px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        margin-top: 10px;
    }
    
    button[type="submit"]:hover {
        background-color: #45a049;
    }
    
    p {
        margin: 10px 0;
        font-size: 16px;
    }
    
    p strong {
        color: #333;
        min-width: 150px;
        display: inline-block;
    }
</style>
</head>
<body>
   <h2>Flight Details</h2>
   <c:if test="${not empty flight}">
       <p><strong>ID:</strong> ${flight.getId()}</p>
       <p><strong>First Name:</strong> ${flight.getDepartureDestination().getCountry()} - ${flight.getDepartureDestination().getCity()}</p>
       <p><strong>Last Name:</strong> ${flight.getArrivalDestination().getCountry()} - ${flight.getArrivalDestination().getCity()}</p>
       <p><strong>Email:</strong> ${flight.getPrice()}</p>
       
       <c:url var="detailsUrl" value="/flight-management"> }>
                <c:param name="id" value="${flight.getId()}" />
       </c:url>
       
       <form action="${detailsUrl}" method="post">
          <input type="hidden" name="_method" value="PUT">
          <input type="hidden" name="id" value="${flight.getId()}">
          
          <label>Departure Destination</label>
          <select name="departureId" required>
              <c:forEach items="${destinations}" var="destination">
                  <option value="${destination.getId()}" ${destination.getId() == flight.getDepartureDestination().getId() ? 'selected' : ''}>${destination.getCountry()} - ${destination.getCity()}</option>
              </c:forEach>
          </select>

          <label>Arrival Destination</label>
          <select name="arrivalId" required>
              <c:forEach items="${destinations}" var="destination">
                  <option value="${destination.getId()}" ${destination.getId() == flight.getArrivalDestination().getId() ? 'selected' : ''}>${destination.getCountry()} - ${destination.getCity()}</option>
              </c:forEach>
          </select>

          <label>Departure Date & Time</label>
          <input value="${flight.getDepartureDate()}" type="datetime-local" name="departureTime" required>

          <label>Arrival / Return Date & Time</label>
          <input value="${flight.getReturnDate()}" type="datetime-local" name="arrivalTime">

          <label>Price</label>
          <input value="${flight.getPrice()}" type="number" name="price" step="0.01" min="0.01" required>

          <label>Available Seats</label>
          <input value="${flight.getAvailableSeats()}" type="number" name="availableSeats" min="0" required>

          <label>Image URL</label>
          <input value="${flight.getImageUrl()}" type="text" name="imageUrl">

          <button type="submit">Update Flight</button>
      </form>
   </c:if>
   
   
   
</body>
</html>