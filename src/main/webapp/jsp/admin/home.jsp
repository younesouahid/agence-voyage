<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Dashboard</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/reservations2.css">
</head>

<body>
  <div class="layout">

    <!-- SIDEBAR -->
    <aside class="sidebar" aria-label="Sidebar">
      <div class="sb-top">
        <div class="logo">
          <span class="logo-word">Trego</span>
        </div>
      </div>

      <nav class="sb-nav" aria-label="Main navigation">
        <a class="sb-link is-active" href="${pageContext.request.contextPath}/admdashboard">
          <span class="sb-ic" aria-hidden="true">
            <!-- grid icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M4 4h7v7H4V4Zm9 0h7v7h-7V4ZM4 13h7v7H4v-7Zm9 0h7v7h-7v-7Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round"/></svg>
          </span>
          <span>Dashboard</span>
        </a>

        <a class="sb-link" href="${pageContext.request.contextPath}/ReservationManagement">
          <span class="sb-ic" aria-hidden="true">
            <!-- calendar icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M8 3v3m8-3v3M4 9h16M6 5h12a2 2 0 0 1 2 2v13a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span data-label="bookings">Bookings</span>
        </a>

        <!-- admin-only -->
        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/user-management">
          <span class="sb-ic" aria-hidden="true">
            <!-- users icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M9 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z" stroke="currentColor" stroke-width="2"/><path d="M22 21v-2a3 3 0 0 0-2.2-2.9" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M18 3.1a4 4 0 0 1 0 7.8" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>Users</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/destination-management">
          <span class="sb-ic" aria-hidden="true">
            <!-- location icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M12 21s7-4.4 7-11a7 7 0 1 0-14 0c0 6.6 7 11 7 11Z" stroke="currentColor" stroke-width="2"/><path d="M12 10.5a2.5 2.5 0 1 0 0-5 2.5 2.5 0 0 0 0 5Z" stroke="currentColor" stroke-width="2"/></svg>
          </span>
          <span>Destinations</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/flight-management">
          <span class="sb-ic" aria-hidden="true">
            <!-- plane icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M2 16l20-6-20-6 5 6-5 6Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round"/></svg>
          </span>
          <span>Flights</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/hotel-management">
          <span class="sb-ic" aria-hidden="true">
            <!-- hotel icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M3 11h18v10H3V11Z" stroke="currentColor" stroke-width="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4" stroke="currentColor" stroke-width="2"/><path d="M7 17h.01M17 17h.01" stroke="currentColor" stroke-width="3" stroke-linecap="round"/></svg>
          </span>
          <span>Hotels</span>
        </a>

        <a class="sb-link is-admin" href="${pageContext.request.contextPath}/circuit-management">
          <span class="sb-ic" aria-hidden="true">
            <!-- list icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M4 7h16M4 12h10M4 17h16" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>Circuits</span>
        </a>

        <!-- client-only -->
        <a class="sb-link is-client" href="#" style="display:none;">
          <span class="sb-ic" aria-hidden="true">
            <!-- wallet icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M3 7h18v12H3V7Z" stroke="currentColor" stroke-width="2"/><path d="M17 11h4v4h-4a2 2 0 0 1 0-4Z" stroke="currentColor" stroke-width="2"/></svg>
          </span>
          <span>Payments</span>
        </a>

        <a class="sb-link is-client" href="#" style="display:none;">
          <span class="sb-ic" aria-hidden="true">
            <!-- user icon -->
            <svg viewBox="0 0 24 24" fill="none"><path d="M12 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z" stroke="currentColor" stroke-width="2"/><path d="M20 21a8 8 0 1 0-16 0" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </span>
          <span>My Profile</span>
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
      <!-- TOPBAR -->
      <header class="topbar" aria-label="Topbar">
        <div class="topbar-left">
          <h1 class="page-title">Dashboard</h1>
          <p class="page-sub" id="welcomeLine">Hello, welcome back!</p>
        </div>

        <div class="topbar-right">
          <label class="search" aria-label="Search anything">
            <input type="search" placeholder="Search anything" />
            <span class="search-ic" aria-hidden="true">
              <svg viewBox="0 0 24 24" fill="none"><path d="M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16Z" stroke="currentColor" stroke-width="2"/><path d="M21 21l-4.3-4.3" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
            </span>
          </label>

          <button class="icon-btn" type="button" aria-label="Notifications">
            <svg viewBox="0 0 24 24" fill="none"><path d="M18 8a6 6 0 1 0-12 0c0 7-3 7-3 7h18s-3 0-3-7Z" stroke="currentColor" stroke-width="2" stroke-linejoin="round"/><path d="M13.7 21a2 2 0 0 1-3.4 0" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
          </button>

          <div class="profile">
            <img class="profile-ava" src="https://picsum.photos/seed/orlando/120/120" alt="Profile photo">
            <div class="profile-meta">
              <strong id="profileName">Zakaria Kaoukab</strong>
              <span id="profileRole">Admin</span>
            </div>
          </div>
        </div>
      </header>

      <!-- CONTENT -->
      <section class="content">
        <!-- STAT CARDS -->
        <div class="stats">
          <article class="stat-card">
            <div class="stat-ic">
              <svg viewBox="0 0 24 24" fill="none"><path d="M8 3v3m8-3v3M4 9h16M6 5h12a2 2 0 0 1 2 2v13a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
            </div>
            <div>
              <p class="stat-label" id="stat1Label">Total Services</p>
              <h3 class="stat-value" id="stat1Value"><c:out value="${totalServices}" default="0"/></h3>
            </div>
          </article>

          <article class="stat-card">
            <div class="stat-ic">
              <svg viewBox="0 0 24 24" fill="none"><path d="M4 4h16v16H4V4Z" stroke="currentColor" stroke-width="2"/><path d="M8 8h8M8 12h8M8 16h5" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>
            </div>
            <div>
              <p class="stat-label" id="stat2Label">Total Bookings</p>
              <h3 class="stat-value" id="stat2Value"><c:out value="${totalBookings}" default="0"/></h3>
            </div>
          </article>

          <article class="stat-card is-admin" id="adminStatCard">
            <div class="stat-ic">
              <svg viewBox="0 0 24 24" fill="none"><path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" stroke="currentColor" stroke-width="2" stroke-linecap="round"/><path d="M9 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z" stroke="currentColor" stroke-width="2"/></svg>
            </div>
            <div>
              <p class="stat-label">Total Clients</p>
              <h3 class="stat-value"><c:out value="${totalClients}" default="0"/></h3>
            </div>
          </article>
        </div>

        <!-- MAIN GRID -->
        <div class="dash-grid">

          <!-- LEFT: donut -->
          <article class="panel">
            <div class="panel-head">
              <h3>Booking Breakdown</h3>
              <button class="chip" type="button">All Time</button>
            </div>

            <div class="donut-wrap">
              <div class="donut" aria-label="Total booked donut">
                <div class="donut-center">
                  <span class="donut-muted">Total Booked</span>
                  <strong class="donut-num" id="donutValue"><c:out value="${totalBookings}" default="0"/></strong>
                </div>
              </div>

              <div class="legend">
                <div class="lg"><span class="sw sw-1"></span><span>Flights (<c:out value="${totalFlightBookings}" default="0"/>)</span></div>
                <div class="lg"><span class="sw sw-2"></span><span>Hotels (<c:out value="${totalHotelBookings}" default="0"/>)</span></div>
                <div class="lg"><span class="sw sw-3"></span><span>Circuits (<c:out value="${totalCircuitBookings}" default="0"/>)</span></div>
              </div>
            </div>
          </article>

          <!-- MIDDLE: bars -->
          <article class="panel">
            <div class="panel-head">
              <div>
                <h3>Service Statistics</h3>
                <p class="panel-sub">Total Revenue <strong id="revenueVal">$<c:out value="${totalRevenue}" default="0"/></strong></p>
              </div>
              <button class="chip" type="button">All Time</button>
            </div>

            <div class="bars">
              <div class="bars-top">
                <span class="mini-dot"></span><span class="mini-label">Flights</span>
                <span class="mini-dot dot2"></span><span class="mini-label">Hotels</span>
                <span class="mini-dot dot3"></span><span class="mini-label">Circuits</span>
              </div>

              <div style="padding: 20px;">
                <div style="margin-bottom: 15px;">
                  <div style="display: flex; justify-content: space-between; margin-bottom: 5px;">
                    <span>✈️ Flights Available</span>
                    <strong><c:out value="${totalFlights}" default="0"/></strong>
                  </div>
                  <div style="background: #e0e0e0; height: 8px; border-radius: 4px;">
                    <div style="background: #a1896eff; height: 8px; border-radius: 4px; width: ${totalFlights > 0 ? (totalFlights * 100 / (totalFlights + totalHotels + totalCircuits)) : 0}%;"></div>
                  </div>
                </div>
                
                <div style="margin-bottom: 15px;">
                  <div style="display: flex; justify-content: space-between; margin-bottom: 5px;">
                    <span>🏨 Hotels Available</span>
                    <strong><c:out value="${totalHotels}" default="0"/></strong>
                  </div>
                  <div style="background: #e0e0e0; height: 8px; border-radius: 4px;">
                    <div style="background: #bfaf9cff; height: 8px; border-radius: 4px; width: ${totalHotels > 0 ? (totalHotels * 100 / (totalFlights + totalHotels + totalCircuits)) : 0}%;"></div>
                  </div>
                </div>
                
                <div style="margin-bottom: 15px;">
                  <div style="display: flex; justify-content: space-between; margin-bottom: 5px;">
                    <span>🗺️ Circuits Available</span>
                    <strong><c:out value="${totalCircuits}" default="0"/></strong>
                  </div>
                  <div style="background: #e0e0e0; height: 8px; border-radius: 4px;">
                    <div style="background: #a1896eff; height: 8px; border-radius: 4px; width: ${totalCircuits > 0 ? (totalCircuits * 100 / (totalFlights + totalHotels + totalCircuits)) : 0}%;"></div>
                  </div>
                </div>
              </div>
            </div>
          </article>

          <!-- RIGHT: Recent Reservations -->
          <article class="panel">
            <div class="panel-head">
              <h3>Recent Flight Bookings</h3>
              <button class="dots" type="button" aria-label="More">⋯</button>
            </div>

            <div class="appt-list" id="apptList">
              <c:choose>
                <c:when test="${not empty flightReservations}">
                  <c:forEach items="${flightReservations}" var="reservation" begin="0" end="4">
                    <div class="appt">
                      <div class="appt-day">
                        <strong>${reservation.flight.departureDate.dayOfMonth}</strong>
                        <span>${reservation.flight.departureDate.month.toString().substring(0, 3)}</span>
                      </div>
                      <div class="appt-main">
                        <p class="appt-time">Status: ${reservation.status}</p>
                        <h4 class="appt-title">${reservation.flight.departureDestination.city} → ${reservation.flight.arrivalDestination.city}</h4>
                        <p class="appt-sub">${reservation.user.firstName} ${reservation.user.lastName} - $${reservation.flight.price}</p>
                      </div>
                    </div>
                  </c:forEach>
                </c:when>
                <c:otherwise>
                  <div class="mutebox">
                    <p class="muted">No flight bookings yet.</p>
                  </div>
                </c:otherwise>
              </c:choose>
            </div>

            <div class="panel-head" style="margin-top:12px;">
              <h3>Recent Hotel Bookings</h3>
              <button class="dots" type="button" aria-label="More">⋯</button>
            </div>

            <div class="appt-list">
              <c:choose>
                <c:when test="${not empty hotelReservations}">
                  <c:forEach items="${hotelReservations}" var="reservation" begin="0" end="2">
                    <div class="appt">
                      <div class="appt-day dark">
                        <strong>${reservation.checkInDate.dayOfMonth}</strong>
                        <span>${reservation.checkInDate.month.toString().substring(0, 3)}</span>
                      </div>
                      <div class="appt-main">
                        <p class="appt-time">Check-in to Check-out</p>
                        <h4 class="appt-title">${reservation.hotel.name}</h4>
                        <p class="appt-sub">${reservation.user.firstName} ${reservation.user.lastName} - ${reservation.hotel.destination.city}</p>
                      </div>
                    </div>
                  </c:forEach>
                </c:when>
                <c:otherwise>
                  <div class="mutebox">
                    <p class="muted">No hotel bookings yet.</p>
                  </div>
                </c:otherwise>
              </c:choose>
            </div>
          </article>
        </div>
        
        <!-- ADDITIONAL STATS SECTION -->
        <div class="dash-grid" style="margin-top: 24px;">
          
          <!-- User Statistics -->
          <article class="panel">
            <div class="panel-head">
              <h3>User Statistics</h3>
              <button class="chip" type="button">Overview</button>
            </div>
            
            <div style="padding: 20px;">
              <div style="margin-bottom: 20px;">
                <div style="display: flex; justify-content: space-between; align-items: center; padding: 12px; background: #f5f5f5; border-radius: 8px; margin-bottom: 10px;">
                  <div>
                    <p style="color: #666; font-size: 14px; margin: 0;">Total Users</p>
                    <h3 style="margin: 5px 0 0 0; font-size: 24px;"><c:out value="${totalUsers}" default="0"/></h3>
                  </div>
                  <div style="font-size: 32px;">👥</div>
                </div>
                
                <div style="display: flex; justify-content: space-between; align-items: center; padding: 12px; background: #bfaf9cff; border-radius: 8px; margin-bottom: 10px;">
                  <div>
                    <p style="color: #a1896eff; font-size: 14px; margin: 0;">Clients</p>
                    <h3 style="margin: 5px 0 0 0; font-size: 24px; color: #a1896eff;"><c:out value="${totalClients}" default="0"/></h3>
                  </div>
                  <div style="font-size: 32px;">👤</div>
                </div>
                
                <div style="display: flex; justify-content: space-between; align-items: center; padding: 12px; background: #e7e1daff; border-radius: 8px;">
                  <div>
                    <p style="color: #bfaf9cff; font-size: 14px; margin: 0;">Staff Members</p>
                    <h3 style="margin: 5px 0 0 0; font-size: 24px; color: #bfaf9cff;"><c:out value="${totalStaff}" default="0"/></h3>
                  </div>
                  <div style="font-size: 32px;">👨‍💼</div>
                </div>
              </div>
            </div>
          </article>
          
          <!-- Circuit Bookings -->
          <article class="panel">
            <div class="panel-head">
              <h3>Recent Circuit Bookings</h3>
              <button class="dots" type="button" aria-label="More">⋯</button>
            </div>
            
            <div class="appt-list">
              <c:choose>
                <c:when test="${not empty circuitReservations}">
                  <c:forEach items="${circuitReservations}" var="reservation" begin="0" end="5">
                    <div class="appt">
                      <div class="appt-day" style="background: #a1896eff;">
                        <strong>${reservation.circuit.startDate.dayOfMonth}</strong>
                        <span>${reservation.circuit.startDate.month.toString().substring(0, 3)}</span>
                      </div>
                      <div class="appt-main">
                        <p class="appt-time">${reservation.circuit.duration} days - Status: ${reservation.status}</p>
                        <h4 class="appt-title">${reservation.circuit.name}</h4>
                        <p class="appt-sub">${reservation.user.firstName} ${reservation.user.lastName} - $${reservation.circuit.price}</p>
                      </div>
                    </div>
                  </c:forEach>
                </c:when>
                <c:otherwise>
                  <div class="mutebox">
                    <p class="muted">No circuit bookings yet.</p>
                  </div>
                </c:otherwise>
              </c:choose>
            </div>
          </article>
          
          <!-- Revenue Breakdown -->
          <article class="panel">
            <div class="panel-head">
              <h3>Revenue Overview</h3>
              <button class="chip" type="button">Financial</button>
            </div>
            
            <div style="padding: 20px;">
              <div style="text-align: center; padding: 20px; background: linear-gradient(135deg, #bfaf9cff 0%, #a1896eff 100%); border-radius: 12px; color: white; margin-bottom: 20px;">
                <p style="margin: 0; font-size: 14px; opacity: 0.9;">Total Revenue</p>
                <h2 style="margin: 10px 0 0 0; font-size: 32px; font-weight: bold;">$<c:out value="${totalRevenue}" default="0.00"/></h2>
              </div>
              
              <div style="border-top: 2px solid #e0e0e0; padding-top: 15px;">
                <h4 style="margin: 0 0 15px 0; color: #666;">Booking Summary</h4>
                
                <div style="display: flex; justify-content: space-between; padding: 10px 0; border-bottom: 1px solid #f0f0f0;">
                  <span style="color: #666;">✈️ Flight Bookings</span>
                  <strong style="color: #a1896eff;"><c:out value="${totalFlightBookings}" default="0"/></strong>
                </div>
                
                <div style="display: flex; justify-content: space-between; padding: 10px 0; border-bottom: 1px solid #f0f0f0;">
                  <span style="color: #666;">🏨 Hotel Bookings</span>
                  <strong style="color: #bfaf9cff;"><c:out value="${totalHotelBookings}" default="0"/></strong>
                </div>
                
                <div style="display: flex; justify-content: space-between; padding: 10px 0; border-bottom: 1px solid #f0f0f0;">
                  <span style="color: #666;">🗺️ Circuit Bookings</span>
                  <strong style="color: #e7e1daff;"><c:out value="${totalCircuitBookings}" default="0"/></strong>
                </div>
                
                <div style="display: flex; justify-content: space-between; padding: 10px 0; margin-top: 10px; background: #f5f5f5; padding: 12px; border-radius: 8px;">
                  <span style="font-weight: bold;">Total Bookings</span>
                  <strong style="font-size: 18px; color: #333;"><c:out value="${totalBookings}" default="0"/></strong>
                </div>
              </div>
            </div>
          </article>
          
        </div>
        
        <!-- TOP SERVICES SECTION -->
        <div style="margin-top: 32px;">
          <h2 style="margin-bottom: 20px; color: #333;">Available Services Overview</h2>
          
          <div class="dash-grid">
            
            <!-- Top Flights -->
            <article class="panel">
              <div class="panel-head">
                <h3>✈️ Available Flights</h3>
                <button class="chip" type="button"><c:out value="${totalFlights}" default="0"/> Total</button>
              </div>
              
              <div style="padding: 20px; max-height: 400px; overflow-y: auto;">
                <c:choose>
                  <c:when test="${not empty allFlights}">
                    <table style="width: 100%; border-collapse: collapse;">
                      <thead>
                        <tr style="border-bottom: 2px solid #e0e0e0; text-align: left;">
                          <th style="padding: 10px; color: #666; font-size: 13px;">Route</th>
                          <th style="padding: 10px; color: #666; font-size: 13px;">Date</th>
                          <th style="padding: 10px; color: #666; font-size: 13px; text-align: right;">Price</th>
                          <th style="padding: 10px; color: #666; font-size: 13px; text-align: center;">Seats</th>
                        </tr>
                      </thead>
                      <tbody>
                        <c:forEach items="${allFlights}" var="flight" begin="0" end="9">
                          <tr style="border-bottom: 1px solid #f0f0f0;">
                            <td style="padding: 12px; font-size: 14px;">
                              <strong>${flight.departureDestination.city}</strong> → ${flight.arrivalDestination.city}
                            </td>
                            <td style="padding: 12px; font-size: 13px; color: #666;">
                              ${flight.departureDate.toString().substring(0, 10)}
                            </td>
                            <td style="padding: 12px; font-size: 14px; font-weight: bold; color: #a1896eff; text-align: right;">
                              $${flight.price}
                            </td>
                            <td style="padding: 12px; text-align: center;">
                              <span style="background: ${flight.availableSeats > 10 ? '#e7e1daff' : '#bfaf9cff'}; 
                                           color: ${flight.availableSeats > 10 ? '#a1896eff' : '#a1896eff'}; 
                                           padding: 4px 12px; border-radius: 12px; font-size: 12px; font-weight: bold;">
                                ${flight.availableSeats}
                              </span>
                            </td>
                          </tr>
                        </c:forEach>
                      </tbody>
                    </table>
                  </c:when>
                  <c:otherwise>
                    <div class="mutebox">
                      <p class="muted">No flights available yet.</p>
                    </div>
                  </c:otherwise>
                </c:choose>
              </div>
            </article>
            
            <!-- Top Hotels -->
            <article class="panel">
              <div class="panel-head">
                <h3>🏨 Available Hotels</h3>
                <button class="chip" type="button"><c:out value="${totalHotels}" default="0"/> Total</button>
              </div>
              
              <div style="padding: 20px; max-height: 400px; overflow-y: auto;">
                <c:choose>
                  <c:when test="${not empty allHotels}">
                    <table style="width: 100%; border-collapse: collapse;">
                      <thead>
                        <tr style="border-bottom: 2px solid #e0e0e0; text-align: left;">
                          <th style="padding: 10px; color: #666; font-size: 13px;">Hotel Name</th>
                          <th style="padding: 10px; color: #666; font-size: 13px;">Location</th>
                          <th style="padding: 10px; color: #666; font-size: 13px; text-align: right;">Price/Night</th>
                          <th style="padding: 10px; color: #666; font-size: 13px; text-align: center;">Rooms</th>
                        </tr>
                      </thead>
                      <tbody>
                        <c:forEach items="${allHotels}" var="hotel" begin="0" end="9">
                          <tr style="border-bottom: 1px solid #f0f0f0;">
                            <td style="padding: 12px; font-size: 14px;">
                              <strong>${hotel.name}</strong>
                            </td>
                            <td style="padding: 12px; font-size: 13px; color: #666;">
                              ${hotel.destination.city}, ${hotel.destination.country}
                            </td>
                            <td style="padding: 12px; font-size: 14px; font-weight: bold; color: #bfaf9cff; text-align: right;">
                              $${hotel.pricePerNight}
                            </td>
                            <td style="padding: 12px; text-align: center;">
                              <span style="background: ${hotel.availableRooms > 5 ? '#e7e1daff' : '#bfaf9cff'}; 
                                           color: ${hotel.availableRooms > 5 ? '#a1896eff' : '#a1896eff'}; 
                                           padding: 4px 12px; border-radius: 12px; font-size: 12px; font-weight: bold;">
                                ${hotel.availableRooms}
                              </span>
                            </td>
                          </tr>
                        </c:forEach>
                      </tbody>
                    </table>
                  </c:when>
                  <c:otherwise>
                    <div class="mutebox">
                      <p class="muted">No hotels available yet.</p>
                    </div>
                  </c:otherwise>
                </c:choose>
              </div>
            </article>
            
            <!-- Top Circuits -->
            <article class="panel">
              <div class="panel-head">
                <h3>🗺️ Available Circuits</h3>
                <button class="chip" type="button"><c:out value="${totalCircuits}" default="0"/> Total</button>
              </div>
              
              <div style="padding: 20px; max-height: 400px; overflow-y: auto;">
                <c:choose>
                  <c:when test="${not empty allCircuits}">
                    <table style="width: 100%; border-collapse: collapse;">
                      <thead>
                        <tr style="border-bottom: 2px solid #e0e0e0; text-align: left;">
                          <th style="padding: 10px; color: #666; font-size: 13px;">Circuit Name</th>
                          <th style="padding: 10px; color: #666; font-size: 13px;">Country</th>
                          <th style="padding: 10px; color: #666; font-size: 13px; text-align: center;">Duration</th>
                          <th style="padding: 10px; color: #666; font-size: 13px; text-align: right;">Price</th>
                        </tr>
                      </thead>
                      <tbody>
                        <c:forEach items="${allCircuits}" var="circuit" begin="0" end="9">
                          <tr style="border-bottom: 1px solid #f0f0f0;">
                            <td style="padding: 12px; font-size: 14px;">
                              <strong>${circuit.name}</strong>
                            </td>
                            <td style="padding: 12px; font-size: 13px; color: #666;">
                              ${circuit.country}
                            </td>
                            <td style="padding: 12px; text-align: center;">
                              <span style="background: #bfaf9cff; color: #a1896eff; padding: 4px 12px; border-radius: 12px; font-size: 12px; font-weight: bold;">
                                ${circuit.duration} days
                              </span>
                            </td>
                            <td style="padding: 12px; font-size: 14px; font-weight: bold; color: #e7e1daff; text-align: right;">
                              $${circuit.price}
                            </td>
                          </tr>
                        </c:forEach>
                      </tbody>
                    </table>
                  </c:when>
                  <c:otherwise>
                    <div class="mutebox">
                      <p class="muted">No circuits available yet.</p>
                    </div>
                  </c:otherwise>
                </c:choose>
              </div>
            </article>
            
          </div>
        </div>
      </section>
    </main>

  </div>

  <script src="dashboard.js"></script>
</body>
</html>