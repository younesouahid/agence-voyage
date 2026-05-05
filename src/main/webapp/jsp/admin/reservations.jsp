<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Bookings</title>
   <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/reservations2.css">
</head>

<body data-page="bookings">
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

        <a class="sb-link is-active" href="${pageContext.request.contextPath}/ReservationManagement">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M8 3v3m8-3v3M4 9h16M6 5h12a2 2 0 0 1 2 2v13a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>Bookings</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/user-management">
          <span class="sb-ic" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none"><path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M9 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z" stroke="currentColor" stroke-width="2"/><path d="M22 21v-2a3 3 0 0 0-2.2-2.9" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M18 3.1a4 4 0 0 1 0 7.8" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>Users</span>
        </a>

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

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/hotel-management">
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
          <h1 class="page-title">Bookings</h1>
          <p class="page-sub">All reservations made by clients (admin)</p>
        </div>

        <div class="topbar-right">
          <div class="profile">
            <img class="profile-ava" src="https://picsum.photos/seed/bookings/120/120" alt="Profile photo">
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
            <h2>All bookings</h2>
            <p>Use tabs to switch between Flights / Hotels / Tourist Circuits</p>
          </div>

          <div class="actions">
            <div class="tabs" role="tablist" aria-label="Booking category">
              <button class="tab-btn is-active" type="button" data-tab="flights">
                Flights <span class="badge" id="badgeFlights"><c:out value="${flightReservations.size()}" default="0"/></span>
              </button>
              <button class="tab-btn" type="button" data-tab="hotels">
                Hotels <span class="badge" id="badgeHotels"><c:out value="${hotelReservations.size()}" default="0"/></span>
              </button>
              <button class="tab-btn" type="button" data-tab="circuits">
                Tourist Circuits <span class="badge" id="badgeCircuits"><c:out value="${circuitReservations.size()}" default="0"/></span>
              </button>
            </div>
          </div>
        </div>

        <div class="table-wrap">
          <div class="table-tools">
            <div class="mini-search">
              <input id="tableSearch" type="search" placeholder="Search booking..." />
            </div>
          </div>

          <!-- FLIGHTS TABLE -->
          <div id="flights-table" class="booking-table-section" style="overflow:auto;">
            <table class="table">
              <thead>
                <tr>
                  <th>#</th>
                  <th>Client</th>
                  <th>Email</th>
                  <th>From</th>
                  <th>To</th>
                  <th>Departure</th>
                  <th>Return</th>
                  <th>Price</th>
                  <th>Status</th>
                  <th>Reserved On</th>
                  <th style="text-align:right;">Action</th>
                </tr>
              </thead>
              <tbody>
                <c:forEach var="res" items="${flightReservations}" varStatus="status">
                  <tr class="booking-row" 
                      data-search="<c:out value='${res.user.firstName} ${res.user.lastName} ${res.user.email} ${res.flight.departureDestination.country} ${res.flight.departureDestination.city} ${res.flight.arrivalDestination.country} ${res.flight.arrivalDestination.city} ${res.status}'/>">
                    <td>${status.index + 1}</td>
                    <td><c:out value="${res.user.firstName} ${res.user.lastName}"/></td>
                    <td><c:out value="${res.user.email}"/></td>
                    <td><c:out value="${res.flight.departureDestination.country} - ${res.flight.departureDestination.city}"/></td>
                    <td><c:out value="${res.flight.arrivalDestination.country} - ${res.flight.arrivalDestination.city}"/></td>
                    <td>${res.flight.departureDate}</td>
                    <td>${res.flight.returnDate}</td>
                    <td>$${res.flight.price}</td>
                    <td><span class="status-badge status-${res.status}">${res.status}</span></td>
                    <td>${res.reservationDate}</td>
                    <td class="td-actions">
                      <form method="post" action="<c:url value='/ReservationManagement'/>" style="display:inline;" >
                        <input type="hidden" name="id" value="${res.getId()}" />
                        <input type="hidden" name="type" value="flight" />
                        <button type="submit" class="btn2 danger">Delete</button>
                      </form>
                    </td>
                  </tr>
                </c:forEach>
                <c:if test="${empty flightReservations}">
                  <tr>
                    <td colspan="11" style="text-align:center; padding:2rem; color:#999;">No flight reservations found</td>
                  </tr>
                </c:if>
              </tbody>
            </table>
          </div>

          <!-- HOTELS TABLE -->
          <div id="hotels-table" class="booking-table-section" style="overflow:auto; display:none;">
            <table class="table">
              <thead>
                <tr>
                  <th>#</th>
                  <th>Client</th>
                  <th>Email</th>
                  <th>Hotel</th>
                  <th>Destination</th>
                  <th>Check-in</th>
                  <th>Check-out</th>
                  <th>Price/Night</th>
                  <th>Status</th>
                  <th>Reserved On</th>
                  <th style="text-align:right;">Action</th>
                </tr>
              </thead>
              <tbody>
                <c:forEach var="res" items="${hotelReservations}" varStatus="status">
                  <tr class="booking-row" 
                      data-search="<c:out value='${res.user.firstName} ${res.user.lastName} ${res.user.email} ${res.hotel.name} ${res.hotel.destination.country} ${res.hotel.destination.city} ${res.status}'/>">
                    <td>${status.index + 1}</td>
                    <td><c:out value="${res.user.firstName} ${res.user.lastName}"/></td>
                    <td><c:out value="${res.user.email}"/></td>
                    <td><c:out value="${res.hotel.name}"/></td>
                    <td><c:out value="${res.hotel.destination.country} - ${res.hotel.destination.city}"/></td>
                    <td>${res.checkInDate}</td>
                    <td>${res.checkOutDate}</td>
                    <td>$${res.hotel.pricePerNight}</td>
                    <td><span class="status-badge status-${res.status}">${res.status}</span></td>
                    <td>${res.reservationDate}</td>
                    <td class="td-actions">
                      <form method="post" action="<c:url value='/ReservationManagement'/>" style="display:inline;" >
                        <input type="hidden" name="id" value="${res.getId()}" />
                        <input type="hidden" name="type" value="hotel" />
                        <button type="submit" class="btn2 danger">Delete</button>
                      </form>
                    </td>
                  </tr>
                </c:forEach>
                <c:if test="${empty hotelReservations}">
                  <tr>
                    <td colspan="11" style="text-align:center; padding:2rem; color:#999;">No hotel reservations found</td>
                  </tr>
                </c:if>
              </tbody>
            </table>
          </div>

          <!-- CIRCUITS TABLE -->
          <div id="circuits-table" class="booking-table-section" style="overflow:auto; display:none;">
            <table class="table">
              <thead>
                <tr>
                  <th>#</th>
                  <th>Client</th>
                  <th>Email</th>
                  <th>Circuit</th>
                  <th>Country</th>
                  <th>Start Date</th>
                  <th>Duration</th>
                  <th>Price</th>
                  <th>Status</th>
                  <th>Reserved On</th>
                  <th style="text-align:right;">Action</th>
                </tr>
              </thead>
              <tbody>
                <c:forEach var="res" items="${circuitReservations}" varStatus="status">
                  <tr class="booking-row" 
                      data-search="<c:out value='${res.user.firstName} ${res.user.lastName} ${res.user.email} ${res.circuit.name} ${res.circuit.country} ${res.status}'/>">
                    <td>${status.index + 1}</td>
                    <td><c:out value="${res.user.firstName} ${res.user.lastName}"/></td>
                    <td><c:out value="${res.user.email}"/></td>
                    <td><c:out value="${res.circuit.name}"/></td>
                    <td><c:out value="${res.circuit.country}"/></td>
                    <td>${res.circuit.startDate}</td>
                    <td>${res.circuit.duration} days</td>
                    <td>$${res.circuit.price}</td>
                    <td><span class="status-badge status-${res.status}">${res.status}</span></td>
                    <td>${res.reservationDate}</td>
                    <td class="td-actions">
                      <form method="post" action="<c:url value='/ReservationManagement'/>" style="display:inline;" >
                        <input type="hidden" name="id" value="${res.id}" />
                        <input type="hidden" name="type" value="circuit" />
                        <button type="submit" class="btn2 danger">Delete</button>
                      </form>
                    </td>
                  </tr>
                </c:forEach>
                <c:if test="${empty circuitReservations}">
                  <tr>
                    <td colspan="11" style="text-align:center; padding:2rem; color:#999;">No circuit reservations found</td>
                  </tr>
                </c:if>
              </tbody>
            </table>
          </div>

        </div>

      </section>
    </main>

  </div>

  <script src="${pageContext.request.contextPath}/scripts/adreservations.js"></script>
</body>
</html>