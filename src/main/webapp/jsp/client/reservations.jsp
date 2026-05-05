<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Manage My Bookings</title>
 <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/reservations.css">
</head>

<body>
  <%@ include file="header.jsp" %>
  
  <!-- NAV (same spirit as your site) -->
 

  <main class="page">
    <div class="page-inner">

      <header class="page-head">
        <div class="head-left">
          <a class="back" href="index.html" aria-label="Go back">
            <svg width="18" height="18" viewBox="0 0 24 24" fill="none" aria-hidden="true">
              <path d="M15 18l-6-6 6-6" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
            </svg>
          </a>

          <div class="titles">
            <h1>Manage My Bookings</h1>
            <p>View & manage your reservations (Flights, Hotels, Tourist Circuits).</p>
          </div>
        </div>

        <div class="head-right">
          <div class="searchbox" role="search">
            <svg width="18" height="18" viewBox="0 0 24 24" fill="none" aria-hidden="true">
              <path d="M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16Z" stroke="currentColor" stroke-width="2"/>
              <path d="M21 21l-4.3-4.3" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
            </svg>
            <input id="q" type="text" placeholder="Search booking reference / city / country..." autocomplete="off" />
          </div>
        </div>
      </header>

      <!-- Tabs -->
      <section class="tabs-wrap" aria-label="Booking tabs">
        <div class="tabs" role="tablist" aria-label="Bookings tabs">
          <button class="tab is-active" type="button" data-tab="flights" aria-selected="true">Flights</button>
          <button class="tab" type="button" data-tab="hotels" aria-selected="false">Hotels</button>
          <button class="tab" type="button" data-tab="circuit" aria-selected="false">Tourist Circuit</button>
        </div>

        <div class="meta-strip">
          <span class="meta-pill" id="countPill">Showing: 0 bookings</span>
          <span class="meta-note">UI only — backend logic will be added in JEE.</span>
        </div>
      </section>

      <!-- Table Card -->
      <section class="card" aria-label="Bookings table">
        <div class="card-head">
          <div>
            <h2 id="tableTitle">Flights Bookings</h2>
            <p id="tableSub">Manage your flight reservations.</p>
          </div>

          <div class="card-actions">
            <button class="btn-ghost" type="button" id="exportBtn" title="UI only">Export</button>
            <button class="btn-ghost" type="button" id="refreshBtn" title="UI only">Refresh</button>
          </div>
        </div>

        <div class="table-wrap" role="region" aria-label="Bookings table region" tabindex="0">
          <table class="bookings" aria-label="Bookings">
            <thead>
              <tr>
                <th>Reference</th>
                <th>Type</th>
                <th>Route / Location</th>
                <th>Date</th>
                <th>Status</th>
                <th class="right">Price</th>
                <th class="right">Actions</th>
              </tr>
            </thead>

            <tbody id="tbody">
              <!-- FLIGHTS -->
              <c:if test="${not empty flightReservations}">
              <c:forEach var="flight" items="${flightReservations}">
  <tr data-type="flights">
    <td><span class="ref">TRG-FL-${flight.getId()}</span></td>
    <td><span class="type-chip">Flight</span></td>
    <td>${flight.getFlight().getDepartureDestination().getCity()} → ${flight.getFlight().getArrivalDestination().getCity()}</td>
    <td><fmt:formatDate value="${flight.getFlight().getDepartureDate()}" pattern="yyyy-MM-dd" /></td>
    <td><span class="status ok">${flight.getStatus()}</span></td>
    <td class="right">$${flight.getFlight().getPrice()}</td>
    <td class="right">
    <c:url var="flightDetailsUrl" value="/FlightReservationServlet" />
        
     <form action="${flightDetailsUrl}" method = "post"> 
        <input type="hidden" name="_method" value="DELETE" />
        <input type="hidden" name="id" value="${flight.getId()}" />
        <button class="btn-danger" type="submit" data-cancel>Cancel</button>
      </form>
    </td>
  </tr>
</c:forEach>
                 
  </c:if>
              
              <!-- HOTELS -->
              <c:if test="${not empty hotelReservations}">
               
                     <c:forEach var="hotel" items="${hotelReservations}">
  <tr data-type="hotels">
    <td><span class="ref">TRG-HT-${hotel.getId()}</span></td>
    <td><span class="type-chip">Hotel</span></td>
    <td>${hotel.getHotel().getDestination().getCity()} — ${hotel.getHotel().getName()}</td>
    <td><fmt:formatDate value="${hotel.getCheckInDate()}" pattern="yyyy-MM-dd" /></td>
    <td><span class="status ok">${hotel.getStatus()}</span></td>
    <td class="right">$${hotel.getHotel().getPricePerNight()} / night</td>
    <td class="right">
        <c:url var="hotelDetailsUrl" value="/HotelReservationServlet" />
    
     <form action="${hotelDetailsUrl}" method = "post"> 
        <input type="hidden" name="_method" value="DELETE" />
        <input type="hidden" name="id" value="${hotel.getId()}" />
        <button class="btn-danger" type="submit" data-cancel>Cancel</button>
      </form>
    </td>
  </tr>
</c:forEach>
                
                   
              </c:if>
              

              

              <!-- CIRCUITS -->
              <:if test="${not empty circuitReservations}">
                 <c:forEach var="circuit" items="${circuitReservations}">
  <tr data-type="circuit">
    <td><span class="ref">TRG-TC-${circuit.getId()}</span></td>
    <td><span class="type-chip">Circuit</span></td>
    <td>${circuit.getCircuit().getCountry()} — ${circuit.getCircuit().getName()}</td>
    <td><fmt:formatDate value="${circuit.getCircuit().getStartDate()}" pattern="yyyy-MM-dd" /></td>
    <td><span class="status ok">${circuit.getStatus()}</span></td>
    <td class="right">$${circuit.getCircuit().getPrice()}</td>
    <td class="right">
      <button class="btn-small" type="button">View</button>
      <button class="btn-danger" type="button" data-cancel>Cancel</button>
    </td>
  </tr>
</c:forEach>
              </:if>
              

              
            </tbody>
          </table>
        </div>

        <div class="empty" id="emptyState" hidden>
          <div class="empty-ic" aria-hidden="true">⌗</div>
          <h3>No bookings found</h3>
          <p>Try switching tabs or searching with another keyword.</p>
        </div>
      </section>

    </div>
  </main>




  <script src="${pageContext.request.contextPath}/scripts/reservations.js"></script>
</body>
</html>