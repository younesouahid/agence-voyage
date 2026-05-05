<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Destinations</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/circuit-offer.css">
</head>

<body data-entity="destinations">
  <div class="layout">

    <!-- SIDEBAR (same as dashboard) -->
    <aside class="sidebar" aria-label="Sidebar">
      <div class="sb-top">
        <div class="logo"><span class="logo-word">Trego</span></div>
      </div>

      <nav class="sb-nav" aria-label="Main navigation">
        <a class="sb-link" href="${pageContext.request.contextPath}/admdashboard">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M4 4h7v7H4V4Zm9 0h7v7h-7V4ZM4 13h7v7H4v-7Zm9 0h7v7h-7v-7Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round"/></svg>
          </span><span>Dashboard</span>
        </a>

        <a class="sb-link" href="${pageContext.request.contextPath}/ReservationManagement">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M8 3v3m8-3v3M4 9h16M6 5h12a2 2 0 0 1 2 2v13a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span><span>Bookings</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/user-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M9 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z" stroke="currentColor" stroke-width="2"/><path d="M22 21v-2a3 3 0 0 0-2.2-2.9" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M18 3.1a4 4 0 0 1 0 7.8" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span><span>Users</span>
        </a>

        <a class="sb-link is-admin is-active" href="${pageContext.request.contextPath}/destination-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M12 21s7-4.4 7-11a7 7 0 1 0-14 0c0 6.6 7 11 7 11Z" stroke="currentColor" stroke-width="2"/><path d="M12 10.5a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5Z" stroke="currentColor" stroke-width="2"/></svg>
          </span><span>Destinations</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/flight-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M2 16l20-6-20-6 5 6-5 6Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round"/></svg>
          </span><span>Flights</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/hotel-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M3 11h18v10H3V11Z" stroke="currentColor" stroke-width="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4" stroke="currentColor" stroke-width="2"/><path d="M7 17h.01M17 17h.01" stroke="currentColor" stroke-width="3" stroke-linecap="round"/></svg>
          </span><span>Hotels</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/circuit-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M4 7h16M4 12h10M4 17h16" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span><span>Circuits</span>
        </a>
        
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
          <h1 class="page-title">Destinations</h1>
          <p class="page-sub">Manage destinations (country, city, description)</p>
        </div>
        <div class="topbar-right">
          <div class="profile">
            <img class="profile-ava" src="https://picsum.photos/seed/admin/120/120" alt="Profile photo">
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
            <h2>Destination table</h2>
            <p>Add / edit / delete destinations (UI demo)</p>
          </div>
          <div class="actions">
            <button class="btn2 primary" id="btnAdd" type="button">+ Add Destination</button>
          </div>
        </div>

        <div class="table-wrap">
          <div class="table-tools">
            <div class="mini-search">
              <input id="tableSearch" type="search" placeholder="Search destination..." />
            </div>
            <div style="color:var(--muted);font-weight:900;font-size:12px;">UI only</div>
          </div>

          <div style="overflow:auto;">
            <table class="table">
              <thead>
                <tr>
                  <th>#</th>
                  <th>Country</th>
                  <th>City</th>
                  <th>Description</th>
                  <th style="text-align:right;">Actions</th>
                </tr>
              </thead>
              <tbody id="tbody">
              <c:if test="${not empty destinations}">
                 <c:forEach var="dest" items="${destinations}" varStatus="status">
  <tr>
    <td>${status.index + 1}</td>
    <td>${dest.getCountry()}</td>
    <td>${dest.getCity()}</td>
    <td title="${dest.getDescription()}">
      ${dest.getDescription().length() > 50 ? dest.getDescription().substring(0, 50).concat('…') : dest.getDescription()}
    </td>
    <td class="td-actions">
      <c:url var="deleteUrl" value="/destination-management"  />
      <form action="${deleteUrl}" method="post" style="display:inline;">
          <input type="hidden" name="_method" value="DELETE" />
          <input type="hidden" name="id" value="${dest.getId()}" />
          <button type="submit" class="btn2 danger">Delete</button>
      </form>
      <button class="btn2 btn-edit" type="button"
              data-id="${dest.getId()}"
              data-country="${dest.getCountry()}"
              data-city="${dest.getCity()}"
              data-description="${dest.getDescription()}">Edit</button>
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

  <!-- MODAL -->
  <div class="modal-overlay" id="modalOverlay"></div>
  <div class="modal" id="modal" role="dialog" aria-modal="true">
    <div class="modal-head">
      <div>
        <div style="font-size:12px;color:var(--muted);font-weight:900" id="modeLabel">Add</div>
        <h3><span id="entityLabel">Destinations</span></h3>
      </div>
      <button class="icon-x" id="btnClose" type="button">✕</button>
    </div>
     <c:url var="detailsUrl" value="/destination-management" />
    <form class="form" id="manageForm" action="${detailsUrl}" method="post">
      <input type="hidden" id="destId" name="id" value="" />
      <input type="hidden" id="formMethod" name="_method" value="POST" />

      <div class="form-section" data-form="destinations">
        <div class="grid">
          <div class="field">
            <label>Country</label>
            <input name="country" id="destCountry" type="text" placeholder="Morocco" />
          </div>
          <div class="field">
            <label>City</label>
            <input name="city" id="destCity" type="text" placeholder="Marrakech" />
          </div>
          <div class="field full">
            <label>Description</label>
            <textarea name="description" id="destDescription" placeholder="Write description..."></textarea>
          </div>
        </div>
      </div>

      <!-- hidden sections (shared by JS, safe to keep) -->
      <div class="form-section" data-form="flights" style="display:none;">
        <div class="grid">
          <div class="field"><label>Departure Destination</label><select id="flightDeparture"></select></div>
          <div class="field"><label>Arrival Destination</label><select id="flightArrival"></select></div>
          <div class="field"><label>Departure Date</label><input id="flightDepartureDate" type="datetime-local" /></div>
          <div class="field"><label>Return Date</label><input id="flightReturnDate" type="datetime-local" /></div>
          <div class="field"><label>Price</label><input id="flightPrice" type="number" min="0" /></div>
          <div class="field"><label>Available Seats</label><input id="flightSeats" type="number" min="0" /></div>
          <div class="field full"><label>Image URL</label><input id="flightImageUrl" type="text" placeholder="https://..." /></div>
        </div>
      </div>

      <div class="form-section" data-form="hotels" style="display:none;">
        <div class="grid">
          <div class="field"><label>Name</label><input id="hotelName" type="text" /></div>
          <div class="field"><label>Destination</label><select id="hotelDestination"></select></div>
          <div class="field"><label>Price per Night</label><input id="hotelPrice" type="number" min="0" /></div>
          <div class="field"><label>Available Rooms</label><input id="hotelRooms" type="number" min="0" /></div>
          <div class="field full"><label>Description</label><textarea id="hotelDescription"></textarea></div>
          <div class="field full"><label>Image URL</label><input id="hotelImageUrl" type="text" placeholder="https://..." /></div>
        </div>
      </div>

      <div class="form-section" data-form="circuits" style="display:none;">
        <div class="grid">
          <div class="field"><label>Name</label><input id="circuitName" type="text" /></div>
          <div class="field"><label>Duration (days)</label><input id="circuitDuration" type="number" min="1" /></div>
          <div class="field"><label>Price</label><input id="circuitPrice" type="number" min="0" /></div>
          <div class="field"><label>Start Date</label><input id="circuitStartDate" type="date" /></div>
          <div class="field"><label>Country</label><input id="circuitCountry" type="text" /></div>
          <div class="field full"><label>Description</label><input id="circuitDescription" type="text" /></div>
          <div class="field full"><label>Image URL</label><input id="circuitImageUrl" type="text" placeholder="https://..." /></div>
        </div>
      </div>

      <div class="form-actions">
        <button class="btn2" type="button" id="btnCancel">Cancel</button>
        <button class="btn2 primary" type="submit" id="btnSubmit">Save</button>
      </div>
    </form>
  </div>

  <script src="${pageContext.request.contextPath}/scripts/destinations.js"></script>
</body>
</html>
