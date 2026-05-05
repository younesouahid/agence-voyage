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
   <h2>User Details</h2>
   <c:if test="${not empty user}">
       <p><strong>ID:</strong> ${user.getId()}</p>
       <p><strong>First Name:</strong> ${user.getFirstName()}</p>
       <p><strong>Last Name:</strong> ${user.getLastName()}</p>
       <p><strong>Email:</strong> ${user.getEmail()}</p>
       <p><strong>Phone Number:</strong> ${user.getPhoneNumber()}</p>
       <p><strong>Role:</strong> ${user.getRole()}</p>
       
       <c:url var="detailsUrl" value="/user-management"> }>
                <c:param name="id" value="${user.getId()}" />
       </c:url>
       
       <form action="${detailsUrl}" method="post">
          <input type="hidden" name="_method" value="PUT">
          <input type="hidden" name="id" value="${user.getId()}">
          <label for="firstName">First Name:</label>
          <input type="text" id="firstName" name="firstName" value="${user.getFirstName()}" required><br><br>
          <label for="lastName">Last Name:</label>
          <input type="text" id="lastName" name="lastName" value="${user.getLastName()}" required><br><br>
          <label for="email">Email:</label>
          <input type="email" id="email" name="email" value="${user.getEmail()}" required><br><br>
          <label for="phoneNumber">Phone Number:</label>
          <input type="text" id="phoneNumber" name="phoneNumber" value="${user.getPhoneNumber()}" required><br><br>
          <label for="role">Role:</label>
          <input type="text" id="role" name="role" value="${user.getRole()}" required><br><br>
          <label for="password">Password:</label>
          <input type="text" name="password" value="${user.getPassword()}">
          <button type="submit">Udpate</button>
      </form>
   </c:if>
   
   
   
</body>
</html>