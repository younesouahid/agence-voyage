<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
    
 
  <!-- HEADER (same style as home) -->
  <header class="nav top">
    <div class="nav-inner top-inner">
      <a class="brand" href="index.html">
        <span class="brand-dot dot" aria-hidden="true"></span>
        Trego
      </a>
      <c:url var="detailsUrl1" value="/ReservationServlet" />
      <c:url var="detailsUrl2" value="/home-client" />
      <c:url var="detailsUrl3" value="/InformationServlet" />
      <nav class="nav-links top-nav" aria-label="Main">
        <a href="${detailsUrl2}">Home</a>
        <a href="${detailsUrl1}">My Reservations</a>
        <a href="${detailsUrl3}">Information</a>
      </nav>

      <div class="nav-actions top-actions">
        <c:choose>
          <c:when test="${not empty sessionScope.user}">
            <div class="user-menu">
              <div class="avatar" title="${sessionScope.user.firstName} ${sessionScope.user.lastName}" 
                   aria-label="Profile">
                ${fn:toUpperCase(fn:substring(sessionScope.user.firstName, 0, 1))}
              </div>
              <div class="user-dropdown">
                <div class="user-info">
                  <p class="user-name">${sessionScope.user.firstName} ${sessionScope.user.lastName}</p>
                  <p class="user-email">${sessionScope.user.email}</p>
                </div>
                <div class="dropdown-divider"></div>
                <a href="${detailsUrl3}" class="dropdown-item">
                  <svg width="16" height="16" viewBox="0 0 24 24" fill="none">
                    <path d="M12 12c2.761 0 5-2.239 5-5S14.761 2 12 2 7 4.239 7 7s2.239 5 5 5Z" stroke="currentColor" stroke-width="1.8"/>
                    <path d="M4 22c0-4.418 3.582-8 8-8h0c4.418 0 8 3.582 8 8" stroke="currentColor" stroke-width="1.8"/>
                  </svg>
                  Edit Profile
                </a>
                <a href="${detailsUrl1}" class="dropdown-item">
                  <svg width="16" height="16" viewBox="0 0 24 24" fill="none">
                    <rect x="3" y="6" width="18" height="15" rx="2" stroke="currentColor" stroke-width="1.8"/>
                    <path d="M3 10h18M8 3v6M16 3v6" stroke="currentColor" stroke-width="1.8" stroke-linecap="round"/>
                  </svg>
                  My Reservations
                </a>
                <div class="dropdown-divider"></div>
                <a href="<c:url value='/LogoutServlet'/>" class="dropdown-item logout">
                  <svg width="16" height="16" viewBox="0 0 24 24" fill="none">
                    <path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4M16 17l5-5-5-5M21 12H9" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"/>
                  </svg>
                  Logout
                </a>
              </div>
            </div>
          </c:when>
          <c:otherwise>
            <a href="<c:url value='/login.jsp'/>" class="btn-login">Login</a>
          </c:otherwise>
        </c:choose>
      </div>
    </div>
  </header>

  <style>
    .nav-actions,
    .top-actions {
      display: flex;
      align-items: center;
      gap: 10px;
    }

    .user-menu {
      position: relative;
    }

    .avatar {
      width: 40px;
      height: 40px;
      border-radius: 50%;
      background: linear-gradient(135deg, var(--khaki-beige, #bfaf9c), var(--camel, #ab967d));
      color: white;
      display: flex;
      align-items: center;
      justify-content: center;
      font-weight: 600;
      font-size: 16px;
      cursor: pointer;
      transition: transform 0.2s ease, box-shadow 0.2s ease;
      box-shadow: 0 8px 20px rgba(0,0,0,.12);
      border: 2px solid rgba(255,255,255,.85);
    }

    .avatar:hover {
      transform: scale(1.05);
      box-shadow: 0 10px 24px rgba(171, 150, 125, 0.4);
    }

    .user-dropdown {
      position: absolute;
      top: calc(100% + 10px);
      right: 0;
      background: white;
      border-radius: 12px;
      box-shadow: 0 8px 24px rgba(0, 0, 0, 0.12);
      min-width: 240px;
      opacity: 0;
      visibility: hidden;
      transform: translateY(-10px);
      transition: all 0.3s ease;
      z-index: 1000;
      overflow: hidden;
    }

    .user-menu:hover .user-dropdown {
      opacity: 1;
      visibility: visible;
      transform: translateY(0);
    }

    .user-info {
      padding: 16px;
      background: linear-gradient(135deg, var(--khaki-beige, #bfaf9c), var(--camel, #ab967d));
      color: white;
    }

    .user-name {
      font-weight: 600;
      font-size: 15px;
      margin: 0 0 4px 0;
    }

    .user-email {
      font-size: 13px;
      margin: 0;
      opacity: 0.9;
    }

    .dropdown-divider {
      height: 1px;
      background: #e5e7eb;
      margin: 8px 0;
    }

    .dropdown-item {
      display: flex;
      align-items: center;
      gap: 12px;
      padding: 12px 16px;
      color: #374151;
      text-decoration: none;
      font-size: 14px;
      transition: background-color 0.2s ease;
    }

    .dropdown-item:hover {
      background-color: #f3f4f6;
    }

    .dropdown-item svg {
      flex-shrink: 0;
      stroke: #6b7280;
    }

    .dropdown-item:hover svg {
      stroke: var(--camel, #ab967d);
    }

    .dropdown-item.logout {
      color: #dc2626;
    }

    .dropdown-item.logout:hover {
      background-color: #fee2e2;
    }

    .dropdown-item.logout svg {
      stroke: #dc2626;
    }

    .btn-login {
      padding: 8px 20px;
      background: linear-gradient(135deg, var(--khaki-beige, #bfaf9c), var(--camel, #ab967d));
      color: white;
      border-radius: 20px;
      text-decoration: none;
      font-size: 14px;
      font-weight: 600;
      transition: transform 0.2s ease, box-shadow 0.2s ease;
      box-shadow: 0 2px 8px rgba(171, 150, 125, 0.3);
    }

    .btn-login:hover {
      transform: translateY(-2px);
      box-shadow: 0 4px 12px rgba(171, 150, 125, 0.4);
    }
  </style>