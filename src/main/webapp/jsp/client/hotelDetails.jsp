<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="org.eclipse.model.Hotel" %>
<%
    Hotel hotel = (Hotel) request.getAttribute("hotel");
%>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Hotel Details</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/details.css">
</head>

<body>
  <%@ include file="header.jsp" %>
  
 

  <main class="page">
    <div class="wrap">

      <!-- LEFT -->
      <section class="left" aria-label="Hotel details">
        <div class="head">
          <div>
            <h1 class="title"><%= hotel.getName() %></h1>
            <p class="loc"><%= hotel.getDestination().getCity() %>, <%= hotel.getDestination().getCountry() %></p>
          </div>
        </div>

        <div class="price">
          <strong>$<%= hotel.getPricePerNight() %></strong><span>/ night</span>
        </div>

        <!-- Availability -->
        <div class="avail">
        <form action="<c:url value='/traveler-servlet'/>" method="get">
            <input type="hidden" name="offerId" value="<%= hotel.getId() %>"/>
            <input type="hidden" name="type" value="hotel"/>
          <button type="submit" class="btn-ghost" id="openAvail">
            Order Now
          </button>
          
          </form>

          <button class="btn-icon" id="openAvailIcon" aria-label="Open availability">
            <!-- calendar icon -->
            <svg viewBox="0 0 24 24" fill="none" aria-hidden="true">
              <path d="M8 3v3m8-3v3M4 9h16M6 5h12a2 2 0 0 1 2 2v13a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2Z"
                stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
            </svg>
          </button>
        </div>

        <!-- Facts -->
        <div class="facts">
          <div class="fact">
            <span class="fic">
              <svg viewBox="0 0 24 24" fill="none" aria-hidden="true">
                <path d="M3 10h18M7 10V8a2 2 0 0 1 2-2h6a2 2 0 0 1 2 2v2" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                <path d="M5 10v9m14-9v9M5 19h14" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
              </svg>
            </span>
            <div>
              <div class="ft"><%= hotel.getAvailableRooms() %> Rooms Available</div>
            </div>
          </div>

          <div class="fact">
            <span class="fic">
              <svg viewBox="0 0 24 24" fill="none" aria-hidden="true">
                <path d="M12 2L2 7l10 5 10-5-10-5z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                <path d="M2 17l10 5 10-5" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
              </svg>
            </span>
            <div>
              <div class="ft">Premium Location</div>
            </div>
          </div>

          <div class="fact">
            <span class="fic">
              <svg viewBox="0 0 24 24" fill="none" aria-hidden="true">
                <path d="M12 2L2 7l10 5 10-5-10-5z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                <path d="M2 17l10 5 10-5" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
              </svg>
            </span>
            <div>
              <div class="ft">Free Cancellation</div>
            </div>
          </div>
        </div>

        <!-- Description -->
        <div class="desc">
          <p id="descText" class="desc-text">
            <%= hotel.getDescription() != null ? hotel.getDescription() : "Welcome to " + hotel.getName() + ", located in the heart of " + hotel.getDestination().getCity() + ". Experience comfort and luxury in our well-appointed rooms, complemented by exceptional service and modern amenities. Whether you're traveling for business or leisure, our hotel offers the perfect retreat for your stay." %>
          </p>

          <button class="link" id="toggleMore">Show more</button>
        </div>

        <!-- Amenities -->
        <div class="amen">
          <div class="amen-col">
            <div class="amen-item">→ Free Wi-Fi</div>
            <div class="amen-item">→ Free Parking</div>
            <div class="amen-item">→ Breakfast Included</div>
            <div class="amen-item">→ Air Conditioning</div>
          </div>
          <div class="amen-col">
            <div class="amen-item">→ 24/7 Reception</div>
            <div class="amen-item">→ Room Service</div>
            <div class="amen-item">→ Fitness Center</div>
            <div class="amen-item">→ Swimming Pool</div>
          </div>
        </div>

        <!-- Rating -->
        <div class="rating">
          <div class="stars" aria-hidden="true">★</div>
          <div class="rate">
            <strong>4.82</strong>
            <span>·</span>
            <span>55 reviews</span>
          </div>
        </div>

        <!-- One review sample -->
        <article class="review">
          <div class="rev-head">
            <div class="rev-avatar" aria-hidden="true"></div>
            <div>
              <div class="rev-name">James</div>
              <div class="rev-date">January 2025</div>
            </div>
          </div>
          <p class="rev-text">
               ${hotel.getDescription() } </p>
        </article>
      </section>

      <!-- RIGHT (Gallery) -->
      <section class="right" aria-label="Gallery">
        <div class="gallery">
          <!-- MAIN -->
          <figure class="g g-main">
            <img id="mainImg" 
                 src="<%= hotel.getImageUrl() != null ? hotel.getImageUrl() : "https://picsum.photos/seed/hotel-default/1200/900" %>" 
                 alt="Hotel photo">
          </figure>
        </div>
      </section>

    </div>
  </main>

  <!-- Availability modal -->
  <div class="modal is-hidden" id="availModal" role="dialog" aria-modal="true" aria-label="Availability">
    <div class="modal-backdrop" id="closeAvail"></div>

    <div class="modal-card">
      <div class="modal-top">
        <strong>Check Availability</strong>
        <button class="x" id="closeAvailBtn" aria-label="Close">
          <svg viewBox="0 0 24 24" fill="none" aria-hidden="true">
            <path d="M18 6L6 18M6 6l12 12" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
          </svg>
        </button>
      </div>

      <div class="modal-body">
        <div class="mgrid">
          <div class="mfield">
            <label>Check-in</label>
            <input type="date" />
          </div>
          <div class="mfield">
            <label>Check-out</label>
            <input type="date" />
          </div>
          <div class="mfield">
            <label>Guests</label>
            <select>
              <option>1 guest</option>
              <option selected>2 guests</option>
              <option>3 guests</option>
              <option>4 guests</option>
              <option>5+ guests</option>
            </select>
          </div>
        </div>

        <div class="modal-actions">
          <button class="btn-ghost" id="closeAvailBtn2">Cancel</button>
          <a class="btn-primary" href="traveller-details.html">Continue</a>
        </div>

        <p class="modal-note">
          You'll be able to confirm your booking after entering guest details.
        </p>
      </div>
    </div>
  </div>


  <script src="property-details.js"></script>
</body>
</html>