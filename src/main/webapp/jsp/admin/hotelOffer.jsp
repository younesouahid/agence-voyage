<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Hotels</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/circuit-offer.css">
</head>

<body data-entity="hotels">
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

        <a class="sb-link" href="${pageContext.request.contextPath}/ReservationManagement">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M8 3v3m8-3v3M4 9h16M6 5h12a2 2 0 0 1 2 2v13a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span data-label="bookings">Bookings</span>
        </a>

        <!-- admin-only -->
        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/user-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M9 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z" stroke="currentColor" stroke-width="2"/><path d="M22 21v-2a3 3 0 0 0-2.2-2.9" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M18 3.1a4 4 0 0 1 0 7.8" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>Users</span>
        </a>

        <!-- ADMIN TABLES -->
        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/destination-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M12 21s7-4.4 7-11a7 7 0 1 0-14 0c0 6.6 7 11 7 11Z" stroke="currentColor" stroke-width="2"/><path d="M12 10.5a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5Z" stroke="currentColor" stroke-width="2"/></svg>
          </span>
          <span>Destinations</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/flight-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M2 16l20-6-20-6 5 6-5 6Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round"/></svg>
          </span>
          <span>Flights</span>
        </a>

        <a class="sb-link is-admin is-active" href="${pageContext.request.contextPath}/hotel-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M3 11h18v10H3V11Z" stroke="currentColor" stroke-width="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4" stroke="currentColor" stroke-width="2"/><path d="M7 17h.01M17 17h.01" stroke="currentColor" stroke-width="3" stroke-linecap="round"/></svg>
          </span>
          <span>Hotels</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/circuit-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M4 7h16M4 12h10M4 17h16" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>Circuits</span>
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
          <h1 class="page-title">Hotels</h1>
          <p class="page-sub" id="welcomeLine">Manage hotels (UI demo)</p>
        </div>

        <div class="topbar-right">
          <div class="profile">
            <img class="profile-ava" src="https://picsum.photos/seed/hotels/120/120" alt="Profile photo">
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
            <h2>Hotel table</h2>
            <p>name, destination, pricePerNight, availableRooms, description, imageUrl</p>
          </div>
          <div class="actions">
            <button class="btn2 primary" id="btnAdd" type="button">+ Add Hotel</button>
          </div>
        </div>

        <div class="table-wrap">
          <div class="table-tools">
            <div class="mini-search">
              <input id="tableSearch" type="search" placeholder="Search hotel..." />
            </div>
            <div style="color:var(--muted);font-weight:900;font-size:12px;">UI only — connect to JEE later</div>
          </div>

          <div style="overflow:auto;">
            <table class="table">
              <thead>
                <tr>
                  <th>#</th>
                  <th>Name</th>
                  <th>Destination</th>
                  <th>Price / Night</th>
                  <th>Available Rooms</th>
                  <th>Description</th>
                  <th>Image URL</th>
                  <th style="text-align:right;">Actions</th>
                </tr>
              </thead>
              <tbody id="tbody">
              <c:if test="${not empty hotels }">
                <c:forEach var="hotel" items="${hotels}" varStatus="status">
  <tr>
    <td>${status.index + 1}</td>
    <td>${hotel.getName()}</td>
    <td>${hotel.getDestination().getCity()}, ${hotel.getDestination().getCountry()}</td>
    <td>${hotel.getPricePerNight()}</td>
    <td>${hotel.getAvailableRooms()}</td>
    <td title="${hotel.getDescription()}">
      ${hotel.getDescription().length() > 50 ? hotel.getDescription().substring(0, 50).concat('…') : hotel.getDescription()}
    </td>
    <td>
      <span class="small-link" title="${hotel.getImageUrl()}">
        ${hotel.getImageUrl().length() > 30 ? hotel.getImageUrl().substring(0, 30).concat('...') : hotel.getImageUrl()}
      </span>
    </td>
    <td class="td-actions">
      <c:url var="deleteUrl" value="/hotel-management"  />
      <form action="${deleteUrl}" method="post" style="display:inline;">
          <input type="hidden" name="_method" value="DELETE" />
          <input type="hidden" name="id" value="${hotel.getId()}" />
          <button type="submit" class="btn2 danger">Delete</button>
      </form>
      <button class="btn2 btn-edit" type="button"
              data-id="${hotel.getId()}"
              data-name="${hotel.getName()}"
              data-destinationid="${hotel.getDestination().getId()}"
              data-price="${hotel.getPricePerNight()}"
              data-rooms="${hotel.getAvailableRooms()}"
              data-description="${hotel.getDescription()}"
              data-imageurl="${hotel.getImageUrl()}">Edit</button>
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
        <h3><span id="entityLabel">Hotels</span></h3>
      </div>
      <button class="icon-x" id="btnClose" type="button">✕</button>
    </div>
     <c:url var = "detailsUrl" value="/hotel-management"/>
    <form class="form" id="manageForm" action="${detailsUrl}" method="post" enctype="multipart/form-data">
      <input type="hidden" id="hotelId" name="id" value="" />
      <input type="hidden" id="formMethod" name="_method" value="POST" />

      <!-- HOTELS FORM (MATCHES YOUR BACKEND) -->
      <div class="form-section" data-form="hotels">
        <div class="grid">
          <div class="field">
            <label>Name</label>
            <input name="name" id="hotelName" type="text" placeholder="Hotel Atlas" required />
          </div>

          <div class="field">
            <label>Destination</label>
            <select name="destinationId" id="hotelDestination" required>
              <!-- dashboard.js fills options from demo.destinations -->
              <c:forEach var="dest" items="${destinations}">
                <option value="${dest.getId()}">${dest.getCity()}, ${dest.getCountry()}</option>
              </c:forEach>
            </select>
          </div>

          <div class="field">
            <label>Price Per Night</label>
            <input name="pricePerNight" id="hotelPrice" type="number" min="0" step="0.01" placeholder="0" required />
          </div>

          <div class="field">
            <label>Available Rooms</label>
            <input name="availableRooms" id="hotelRooms" type="number" min="0" placeholder="0" required />
          </div>

          <div class="field full">
            <label>Description</label>
            <textarea name="description" id="hotelDescription" placeholder="Write hotel description..."></textarea>
          </div>

          <div class="field full">
            <label>Hotel Image</label>
            <input name="imageFile" id="hotelImageFile" type="file" accept="image/*" />
            <input type="hidden" id="hotelImageUrl" name="existingImageUrl" value="" />
            <small style="color: var(--muted); font-size: 12px;">Choose an image file from your computer</small>
          </div>
        </div>
      </div>

      <!-- Hidden sections (safe to keep so dashboard.js doesn't crash) -->
      <div class="form-section" data-form="destinations" style="display:none;">
        <div class="grid">
          <div class="field"><label>Country</label><input id="destCountry" type="text"></div>
          <div class="field"><label>City</label><input id="destCity" type="text"></div>
          <div class="field full"><label>Description</label><textarea id="destDescription"></textarea></div>
        </div>
      </div>

      <div class="form-section" data-form="flights" style="display:none;">
        <div class="grid">
          <div class="field"><label>Departure Destination</label><select id="flightDeparture"></select></div>
          <div class="field"><label>Arrival Destination</label><select id="flightArrival"></select></div>
          <div class="field"><label>Departure Date</label><input id="flightDepartureDate" type="datetime-local"></div>
          <div class="field"><label>Return Date</label><input id="flightReturnDate" type="datetime-local"></div>
          <div class="field"><label>Price</label><input id="flightPrice" type="number"></div>
          <div class="field"><label>Available Seats</label><input id="flightSeats" type="number"></div>
          <div class="field full"><label>Image URL</label><input id="flightImageUrl" type="text"></div>
        </div>
      </div>

      <div class="form-section" data-form="circuits" style="display:none;">
        <div class="grid">
          <div class="field"><label>Name</label><input id="circuitName" type="text"></div>
          <div class="field"><label>Duration</label><input id="circuitDuration" type="number"></div>
          <div class="field"><label>Price</label><input id="circuitPrice" type="number"></div>
          <div class="field"><label>Start Date</label><input id="circuitStartDate" type="date"></div>
          <div class="field"><label>Country</label><input id="circuitCountry" type="text"></div>
          <div class="field full"><label>Description</label><input id="circuitDescription" type="text"></div>
          <div class="field full"><label>Image URL</label><input id="circuitImageUrl" type="text"></div>
        </div>
      </div>

      <div class="form-actions">
        <button class="btn2" type="button" id="btnCancel">Cancel</button>
        <button class="btn2 primary" type="submit" id="btnSubmit">Save</button>
      </div>
    </form>
  </div>

 <script src="${pageContext.request.contextPath}/scripts/hotels.js?v=1"></script>
</body>
</html>
