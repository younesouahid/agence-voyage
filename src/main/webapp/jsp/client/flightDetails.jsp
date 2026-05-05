<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    
<%@ page import="org.eclipse.model.Flight" %>
<%
    Flight flight = (Flight) request.getAttribute("flight");
%>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Flight Details</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/details.css">
</head>

<body>
  <%@ include file="header.jsp" %>
  


  <main class="page">
    <div class="wrap">

      <!-- LEFT -->
      <section class="left" aria-label="Flight details">
        <div class="head">
          <div>
            <h1 class="title"><%= flight.getDepartureDestination().getCity() %> to <%= flight.getArrivalDestination().getCity() %></h1>
            <p class="loc"><%= flight.getDepartureDestination().getCountry() %> → <%= flight.getArrivalDestination().getCountry() %></p>
          </div>
        </div>

        <div class="price">
          <strong>$<%= flight.getPrice() %></strong><span>/ person</span>
        </div>

        <!-- Availability -->
        <div class="avail">
          <form action="<c:url value='/traveler-servlet'/>" method="get">
            <input type="hidden" name="offerId" value="<%= flight.getId() %>"/>
            <input type="hidden" name="type" value="flight"/>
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
                <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                <path d="M12 11a4 4 0 1 0 0-8 4 4 0 0 0 0 8Z" stroke="currentColor" stroke-width="2"/>
              </svg>
            </span>
            <div>
              <div class="ft"><%= flight.getAvailableSeats() %> Seats Available</div>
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
              <div class="ft">Departure: <%= flight.getDepartureDate() %></div>
            </div>
          </div>

          <% if (flight.getReturnDate() != null) { %>
          <div class="fact">
            <span class="fic">
              <svg viewBox="0 0 24 24" fill="none" aria-hidden="true">
                <path d="M7 21h10M9 21V7a3 3 0 0 1 6 0v14" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                <path d="M8 12h8" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
              </svg>
            </span>
            <div>
              <div class="ft">Return: <%= flight.getReturnDate() %></div>
            </div>
          </div>
          <% } %>
        </div>

        <!-- Description -->
        <div class="desc">
          <p id="descText" class="desc-text">
            Experience a seamless journey from <%= flight.getDepartureDestination().getCity() %> to <%= flight.getArrivalDestination().getCity() %>. 
            Our premium flight service offers comfort, reliability, and exceptional customer care. Book your seats now and enjoy a memorable travel experience 
            with top-notch amenities and professional service throughout your journey.
          </p>

          <button class="link" id="toggleMore">Show more</button>
        </div>

        <!-- Amenities -->
        <div class="amen">
          <div class="amen-col">
            <div class="amen-item">→ In-flight Entertainment</div>
            <div class="amen-item">→ Complimentary Meals</div>
            <div class="amen-item">→ Wi-Fi Available</div>
            <div class="amen-item">→ Extra Legroom</div>
          </div>
          <div class="amen-col">
            <div class="amen-item">→ Power Outlets</div>
            <div class="amen-item">→ Checked Baggage</div>
            <div class="amen-item">→ Priority Boarding</div>
            <div class="amen-item">→ 24/7 Support</div>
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
              <div class="rev-name">Sarah</div>
              <div class="rev-date">December 2024</div>
            </div>
          </div>
          <p class="rev-text">
            Excellent flight experience! The crew was professional and friendly. Boarding was smooth and the flight departed right on time. Highly recommended!
          </p>
        </article>
      </section>

      <!-- RIGHT (Gallery) -->
      <section class="right" aria-label="Gallery">
        <div class="gallery">
          <!-- MAIN -->
          <figure class="g g-main">
            <img id="mainImg" 
                 src="<%= flight.getImageUrl() != null ? flight.getImageUrl() : "https://picsum.photos/seed/flight-default/1200/900" %>" 
                 alt="Flight photo">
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
            <label>Departure Date</label>
            <input type="date" />
          </div>
          <div class="mfield">
            <label>Return Date</label>
            <input type="date" />
          </div>
          <div class="mfield">
            <label>Passengers</label>
            <select>
              <option>1 passenger</option>
              <option selected>2 passengers</option>
              <option>3 passengers</option>
              <option>4 passengers</option>
              <option>5 passengers</option>
            </select>
          </div>
        </div>

        <div class="modal-actions">
          <button class="btn-ghost" id="closeAvailBtn2">Cancel</button>
          <a class="btn-primary" href="traveller-details.html">Continue</a>
        </div>

        <p class="modal-note">
          You'll be able to confirm your booking after entering passenger details.
        </p>
      </div>
    </div>
  </div>


  <script src="property-details.js"></script>
</body>
</html>