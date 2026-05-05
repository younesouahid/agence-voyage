<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Users</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/circuit-offer.css">
</head>

<body data-entity="users">
  <div class="layout">

    <!-- SIDEBAR -->
    <aside class="sidebar" aria-label="Sidebar">
      <div class="sb-top">
        <div class="logo">
          <span class="logo-word">Trego</span>
        </div>
      </div>

      <nav class="sb-nav" aria-label="Main navigation">
        <a class="sb-link" href="${pageContext.request.contextPath}/admdashboard">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M4 4h7v7H4V4Zm9 0h7v7h-7V4ZM4 13h7v7H4v-7Zm9 0h7v7h-7v-7Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round"/></svg>
          </span>
          <span>Dashboard</span>
        </a>

        <!-- Admin bookings renamed -->
        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/ReservationManagement">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M8 3v3m8-3v3M4 9h16M6 5h12a2 2 0 0 1 2 2v13a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>Bookings</span>
        </a>

        <a class="sb-link is-admin is-active" href="${pageContext.request.contextPath}/user-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M12 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z" stroke="currentColor" stroke-width="2"/><path d="M20 21a8 8 0 1 0-16 0" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>Users</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/destination-management"><span class="sb-ic" aria-hidden="true">
          <svg viewBox="0 0 24 24" fill="none"><path d="M12 21s7-4.4 7-11a7 7 0 1 0-14 0c0 6.6 7 11 7 11Z" stroke="currentColor" stroke-width="2"/><path d="M12 10.5a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5Z" stroke="currentColor" stroke-width="2"/></svg>
        </span><span>Destinations</span></a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/flight-management"><span class="sb-ic" aria-hidden="true">
          <svg viewBox="0 0 24 24" fill="none"><path d="M2 16l20-6-20-6 5 6-5 6Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round"/></svg>
        </span><span>Flights</span></a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/hotel-management"><span class="sb-ic" aria-hidden="true">
          <svg viewBox="0 0 24 24" fill="none"><path d="M3 11h18v10H3V11Z" stroke="currentColor" stroke-width="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4" stroke="currentColor" stroke-width="2"/><path d="M7 17h.01M17 17h.01" stroke="currentColor" stroke-width="3" stroke-linecap="round"/></svg>
        </span><span>Hotels</span></a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/circuit-management"><span class="sb-ic" aria-hidden="true">
          <svg viewBox="0 0 24 24" fill="none"><path d="M4 7h16M4 12h10M4 17h16" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
        </span><span>Circuits</span></a>
       <div class="sb-bottom">
       
        <a class="signout" href="${pageContext.request.contextPath}/LogoutServlet">
          <span aria-hidden="true">⟵</span>
          <span>Sign Out</span>
        </a>
      </div>
      </nav>
    </aside>

    <!-- MAIN -->
    <main class="main">
      <header class="topbar" aria-label="Topbar">
        <div class="topbar-left">
          <h1 class="page-title">Users</h1>
          <p class="page-sub" id="welcomeLine">Manage clients/users (UI demo)</p>
        </div>

        <div class="topbar-right">
          <label class="search" aria-label="Search users">
            <input id="tableSearch" type="search" placeholder="Search by name, email, phone..." />
            <span class="search-ic" aria-hidden="true">
              <svg viewBox="0 0 24 24" fill="none"><path d="M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16Z" stroke="currentColor" stroke-width="2"/><path d="M21 21l-4.3-4.3" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
            </span>
          </label>

          <div class="profile">
            <img class="profile-ava" src="https://picsum.photos/seed/users/120/120" alt="Profile photo">
            <div class="profile-meta">
              <strong id="profileName">Zakaria</strong>
              <span id="profileRole">Admin</span>
            </div>
          </div>
        </div>
      </header>

      <section class="content">
        <div class="page-head">
          <div>
            <h2>User table</h2>
            <p>firstName, lastName, email, password, phoneNumber, role</p>
          </div>
          <div class="actions">
            <button class="btn2 primary" id="btnAdd" type="button">+ Add User</button>
          </div>
        </div>

        <div class="table-wrap">
          <div style="overflow:auto;">
            <table class="table">
              <thead>
                <tr>
                  <th>#</th>
                  <th>First Name</th>
                  <th>Last Name</th>
                  <th>Email</th>
                  <th>Phone</th>
                  <th>Role</th>
                  <th style="text-align:right;">Actions</th>
                </tr>
              </thead>

              <!-- ✅ EXAMPLE USERS HERE -->
              <tbody id="tbody">
              <c:if test="${not empty users}">
                  <c:forEach var="user" items="${users}" varStatus="status">
  <tr>
    <td>${status.index + 1}</td>
    <td>${user.getFirstName()}</td>
    <td>${user.getLastName()}</td>
    <td>${user.getEmail()}</td>
    <td>${user.getPhoneNumber()}</td>
    <td>${user.getRole()}</td>
   <td class="td-actions">
      <c:url var="deleteUrl" value="/user-management"  />
      <form action="${deleteUrl}" method="post" style="display:inline;">
          <input type="hidden" name="_method" value="DELETE" />
          <input type="hidden" name="id" value="${user.getId()}" />
          <button type="submit" class="btn2 danger">Delete</button>
      </form>
      <button class="btn2 btn-edit" type="button"
              data-id="${user.getId()}"
              data-firstname="${user.getFirstName()}"
              data-lastname="${user.getLastName()}"
              data-email="${user.getEmail()}"
              data-phone="${user.getPhoneNumber()}"
              data-role="${user.getRole()}">Edit</button>
    </td>
  </tr>
</c:forEach>
              </c:if>
                   
                   
                

               
              </tbody>
            </table>
          </div>
        </div>
      </section>
    </main>

  </div>

  <!-- MODAL (for your dashboard.js CRUD style) -->
  <div class="modal-overlay" id="modalOverlay"></div>
  <div class="modal" id="modal" role="dialog" aria-modal="true">
    <div class="modal-head">
      <div>
        <div style="font-size:12px;color:var(--muted);font-weight:900" id="modeLabel">Add</div>
        <h3><span id="entityLabel">Users</span></h3>
      </div>
      <button class="icon-x" id="btnClose" type="button">✕</button>
    </div>
     <c:url var="detailsUrl" value="/user-management" />
    <form class="form" id="manageForm" action="${detailsUrl }" method="post">
      <input type="hidden" id="userId" name="id" value="" />
      <input type="hidden" id="formMethod" name="_method" value="POST" />

      <div class="form-section" data-form="users">
        <div class="grid">
          <div class="field">
            <label>First Name</label>
            <input name="firstName" id="userFirstName" type="text" placeholder="Zakaria" />
          </div>

          <div class="field">
            <label>Last Name</label>
            <input name="lastName" id="userLastName" type="text" placeholder="Kaoukab" />
          </div>

          <div class="field full">
            <label>Email</label>
            <input name="email" id="userEmail" type="email" placeholder="name@email.com" />
          </div>

          <div class="field full">
            <label>Password</label>
            <input name="password" id="userPassword" type="password" placeholder="••••••••" />
          </div>

          <div class="field">
            <label>Phone Number</label>
            <input name="phoneNumber" id="userPhone" type="text" placeholder="+212..." />
          </div>

          <div class="field">
            <label>Role</label>
            <select name="role" id="userRole">
              <option value="CLIENT">CLIENT</option>
              <option value="ADMIN">ADMIN</option>
            </select>
          </div>
        </div>
      </div>

      <div class="form-actions">
        <button class="btn2" type="button" id="btnCancel">Cancel</button>
        <button class="btn2 primary" type="submit" id="btnSubmit">Save</button>
      </div>
    </form>
  </div>
 <script src="${pageContext.request.contextPath}/scripts/users.js?v=1"></script>
</body>
</html>