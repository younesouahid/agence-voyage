<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Edit Profile</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/edit-inforamtion.css">
</head>
<body>
<%@ include file="header.jsp" %>
  <main class="page">
    <section class="card" aria-label="Edit Profile">
      <!-- Header -->
      <header class="card__header">
        <div class="card__title">
          <span class="icon" aria-hidden="true">
            <!-- user icon -->
            <svg width="18" height="18" viewBox="0 0 24 24" fill="none">
              <path d="M12 12c2.761 0 5-2.239 5-5S14.761 2 12 2 7 4.239 7 7s2.239 5 5 5Z" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"/>
              <path d="M4 22c0-4.418 3.582-8 8-8h0c4.418 0 8 3.582 8 8" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"/>
            </svg>
          </span>
          <h1>Edit Profile</h1>
        </div>

        <button class="chevron" type="button" aria-label="Go back">
          <!-- chevron -->
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none">
            <path d="M9 18l6-6-6-6" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
          </svg>
        </button>
      </header>

      <!-- Body -->
      <div class="card__body">
       
        <!-- Success Message -->
        <c:if test="${not empty sessionScope.success}">
          <div class="alert alert-success" style="padding: 10px; margin-bottom: 15px; background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; border-radius: 4px;">
            ${sessionScope.success}
          </div>
          <c:remove var="success" scope="session" />
        </c:if>
        
        <!-- Error Message -->
        <c:if test="${not empty requestScope.error}">
          <div class="alert alert-error" style="padding: 10px; margin-bottom: 15px; background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; border-radius: 4px;">
            ${requestScope.error}
          </div>
        </c:if>

        <!-- Form -->
        <form class="form" action="<c:url value='/InformationServlet'/>" method="post">
         

          <!-- Row 1 -->
          <div class="field">
            <label for="firstName">First name</label>
            <input id="firstName" name="firstName" type="text" placeholder="Enter your first name" 
                   value="${sessionScope.user.firstName}" required />
          </div>

          <div class="field">
            <label for="lastName">Last name</label>
            <input id="lastName" name="lastName" type="text" placeholder="Enter your last name" 
                   value="${sessionScope.user.lastName}" required />
          </div>

          <!-- Row 2 -->
          <div class="field">
            <label for="email">Email</label>
            <input id="email" name="email" type="email" placeholder="Enter your email" 
                   value="${sessionScope.user.email}" required />
          </div>

          <div class="field">
            <label for="phoneNumber">Phone number</label>
            <input id="phoneNumber" name="phoneNumber" type="text" placeholder="Enter your phone number" 
                   value="${sessionScope.user.phoneNumber}" />
          </div>


          <!-- Actions -->
          <div class="actions">
            <button type="submit" class="btn btn--primary btn--wide">Update Profile</button>
          </div>
        </form>

        <!-- Divider -->
        <div style="margin: 30px 0; border-top: 2px solid #e0e0e0; position: relative;">
          <div style="position: absolute; top: -12px; left: 50%; transform: translateX(-50%); background: white; padding: 0 15px;">
            <span style="display: inline-flex; align-items: center; gap: 8px; color: #666; font-weight: 500;">
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none">
                <rect x="5" y="11" width="14" height="10" rx="2" stroke="currentColor" stroke-width="1.8"/>
                <path d="M8 11V7a4 4 0 0 1 8 0v4" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"/>
              </svg>
              Change Password
            </span>
          </div>
        </div>

        <!-- Password Success Message -->
        <c:if test="${not empty sessionScope.passwordSuccess}">
          <div class="alert alert-success" style="padding: 10px; margin-bottom: 15px; background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; border-radius: 4px;">
            ${sessionScope.passwordSuccess}
          </div>
          <c:remove var="passwordSuccess" scope="session" />
        </c:if>
        
        <!-- Password Error Message -->
        <c:if test="${not empty requestScope.passwordError}">
          <div class="alert alert-error" style="padding: 10px; margin-bottom: 15px; background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; border-radius: 4px;">
            ${requestScope.passwordError}
          </div>
        </c:if>

        <!-- Password Change Form -->
        <form class="form" action="<c:url value='/ChangePasswordServlet'/>" method="post">
          
          <!-- Current Password -->
          <div class="field">
            <label for="currentPassword">Current Password</label>
            <input id="currentPassword" name="currentPassword" type="password" 
                   placeholder="Enter your current password" required minlength="8" />
          </div>

          <!-- New Password -->
          <div class="field">
            <label for="newPassword">New Password</label>
            <input id="newPassword" name="newPassword" type="password" 
                   placeholder="Enter your new password" required minlength="8" />
          </div>

          <!-- Confirm New Password -->
          <div class="field">
            <label for="confirmPassword">Confirm New Password</label>
            <input id="confirmPassword" name="confirmPassword" type="password" 
                   placeholder="Confirm your new password" required minlength="8" />
          </div>

          <!-- Actions -->
          <div class="actions">
            <button type="submit" class="btn btn--primary btn--wide">Change Password</button>
          </div>
        </form>
      </div>
    </section>
  </main>
</body>
</html>