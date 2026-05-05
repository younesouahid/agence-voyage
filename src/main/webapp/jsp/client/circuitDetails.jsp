<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    
<%@ page import="org.eclipse.model.Circuit" %>
<%
    Circuit circuit = (Circuit) request.getAttribute("circuit");
%>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Circuit Details</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/details.css">
</head>

<body>
  <%@ include file="header.jsp" %>
  
  <main class="page">
    <div class="wrap">

      <!-- LEFT -->
      <section class="left" aria-label="Circuit details">
        <div class="head">
          <div>
            <h1 class="title"><%= circuit.getName() %></h1>
            <p class="loc"><%= circuit.getCountry() %></p>
          </div>
        </div>

        <div class="price">
          <strong>$<%= circuit.getPrice() %></strong><span>/ person</span>
        </div>

        <!-- Availability -->
        <div class="avail">
          <form action="<c:url value='/traveler-servlet'/>" method="get">
            <input type="hidden" name="offerId" value="<%= circuit.getId() %>"/>
            <input type="hidden" name="type" value="circuit"/>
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
                <path d="M12 2L2 7l10 5 10-5-10-5z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
                <path d="M2 17l10 5 10-5" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
              </svg>
            </span>
            <div>
              <div class="ft"><%= circuit.getDuration() %> Days</div>
            </div>
          </div>

          <div class="fact">
            <span class="fic">
              <svg viewBox="0 0 24 24" fill="none" aria-hidden="true">
                <path d="M8 3v3m8-3v3M4 9h16M6 5h12a2 2 0 0 1 2 2v13a2 2 0 0 1-2 2H6a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2Z"
                stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
              </svg>
            </span>
            <div>
              <div class="ft">Start Date: <%= circuit.getStartDate() %></div>
            </div>
          </div>

          <div class="fact">
            <span class="fic">
              <svg viewBox="0 0 24 24" fill="none" aria-hidden="true">
                <path d="M3.5 5.5L5 4l1.5 1.5L8 4l1.5 1.5L11 4l1.5 1.5L14 4l1.5 1.5L17 4l1.5 1.5L20 4v13.5a2 2 0 0 1-2 2h-12a2 2 0 0 1-2-2V4l1.5 1.5z" 
                stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
              </svg>
            </span>
            <div>
              <div class="ft">Guided Tour</div>
            </div>
          </div>
        </div>

        <!-- Description -->
        <div class="desc">
          <p id="descText" class="desc-text">
            <%= circuit.getDescription() != null ? circuit.getDescription() : "Embark on an unforgettable journey through " + circuit.getCountry() + ". This carefully curated circuit offers a perfect blend of cultural experiences, stunning landscapes, and authentic local encounters. Discover hidden gems, iconic landmarks, and create memories that will last a lifetime during this " + circuit.getDuration() + "-day adventure." %>
          </p>

          <button class="link" id="toggleMore">Show more</button>
        </div>

        <!-- Amenities -->
        <div class="amen">
          <div class="amen-col">
            <div class="amen-item">→ Professional Guide</div>
            <div class="amen-item">→ Transportation</div>
            <div class="amen-item">→ Hotel Accommodation</div>
            <div class="amen-item">→ Daily Breakfast</div>
          </div>
          <div class="amen-col">
            <div class="amen-item">→ Entrance Fees</div>
            <div class="amen-item">→ Travel Insurance</div>
            <div class="amen-item">→ Airport Transfers</div>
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
              <div class="rev-name">Maria</div>
              <div class="rev-date">November 2024</div>
            </div>
          </div>
          <p class="rev-text">
              ${circuit.getDescription() }           </p>
        </article>
      </section>

      <!-- RIGHT (Gallery) -->
      <section class="right" aria-label="Gallery">
        <div class="gallery">
          <!-- MAIN -->
          <figure class="g g-main">
            <img id="mainImg" 
                 src="<%= circuit.getImageUrl() != null ? circuit.getImageUrl() : "https://picsum.photos/seed/circuit-default/1200/900" %>" 
                 alt="Circuit photo">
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
            <input type="date" value="<%= circuit.getStartDate() %>" />
          </div>
          <div class="mfield">
            <label>Duration</label>
            <input type="text" value="<%= circuit.getDuration() %> days" readonly />
          </div>
          <div class="mfield">
            <label>Travelers</label>
            <select>
              <option>1 traveler</option>
              <option selected>2 travelers</option>
              <option>3 travelers</option>
              <option>4 travelers</option>
              <option>5+ travelers</option>
            </select>
          </div>
        </div>

        <div class="modal-actions">
          <button class="btn-ghost" id="closeAvailBtn2">Cancel</button>
          <a class="btn-primary" href="traveller-details.html">Continue</a>
        </div>

        <p class="modal-note">
          You'll be able to confirm your booking after entering traveler details.
        </p>
      </div>
    </div>
  </div>


  <script src="property-details.js"></script>
</body>
</html>