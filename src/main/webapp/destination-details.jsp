<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <h2>destination Details</h2>
   <c:if test="${not empty destination}">
       <p><strong>ID:</strong> ${destination.getId()}</p>
       <p><strong>First Name:</strong> ${destination.getCountry()}</p>
       <p><strong>Last Name:</strong> ${destination.getCity()}</p>
       <p><strong>Email:</strong> ${destination.getDescription()}</p>
       
       <c:url var="detailsUrl" value="/destination-management"> }>
                <c:param name="id" value="${destination.getId()}" />
       </c:url>
       
       <form action="${detailsUrl}" method="post">
          <input type="hidden" name="_method" value="PUT">
          <input type="hidden" name="id" value="${destination.getId()}">
          <label for="country">Country</label>
          <input type="text" id="country" name="country" value="${destination.getCountry()}" required><br><br>
          <label for="city">City</label>
          <input type="text" id="city" name="city" value="${destination.getCity()}" required><br><br>
          <label for="description">Description</label>
          <input type="text" id="description" name="description" value="${destination.getDescription()}" required><br><br>
          
          <button type="submit">Udpate</button>
      </form>
   </c:if>
   
   
   
</body>
</html>