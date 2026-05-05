<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <%@ page import="org.eclipse.model.User" %>
    
    
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego – Search flights instantly</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/home.css">
</head>

<body>


  
  <%@ include file="header.jsp" %>
  <%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/LoginServlet");
        return;
    }
%>

  <!-- HERO -->
  <main class="hero">
    <div class="hero-inner">
      <h1 id="heroTitle">Search flights instantly</h1>
      <p>Search great deals on flights and more with one easy search.</p>

     <section class="search-wrap" aria-label="Search">
  <!-- Tabs -->
  <div class="tabs" role="tablist" aria-label="Product tabs">
    <button class="tab active" data-tab="flights" role="tab" aria-selected="true">Flights</button>
    <button class="tab" data-tab="hotels" role="tab" aria-selected="false">Hotels</button>
    <button class="tab" data-tab="circuit" role="tab" aria-selected="false">Tourist Circuit</button>
  </div>

  <!-- Card -->
  <div class="card">
    <!-- Top row (ONLY for Flights) -->
    <div class="card-top" id="cardTop">
      <div class="trip-types" role="radiogroup" aria-label="Trip type">
        <label class="radio"><input type="radio" name="trip" value="oneway"> One Way</label>
        <label class="radio"><input type="radio" name="trip" value="round" checked> Round Trip</label>
      </div>

      <div class="class-select">
        <div class="select-wrap">
          <select class="select" id="cabin">
            <option>Economy</option>
            <option>Premium Economy</option>
            <option>Business</option>
            <option>First</option>
          </select>
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" aria-hidden="true">
            <path d="M7 10l5 5 5-5" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
          </svg>
        </div>
      </div>
    </div>
    
    <c:url var="detailsUrl" value="/home-client"></c:url>

    <!-- FLIGHTS fields -->
    <form  action="${detailsUrl }", method="post">
    <input type="hidden" name="offerType" value="flight">
    
        <div class="fields fields--flights" id="fieldsFlights">
      <!-- From -->
      <div class="field from">
        <svg class="icon" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M12 21s7-4.6 7-11a7 7 0 1 0-14 0c0 6.4 7 11 7 11Z" stroke="currentColor" stroke-width="2"/>
          <path d="M12 10.5a2 2 0 1 0 0-4 2 2 0 0 0 0 4Z" stroke="currentColor" stroke-width="2"/>
        </svg>
        <div class="meta">
          <div class="label">From</div>
          <input class="input" id="from" placeholder="Search Destinations" name="departureDestination" autocomplete="off" />
        </div>
      </div>

      <!-- Swap -->
      <button class="swap" id="swapBtn" title="Swap" aria-label="Swap from and to">
        <svg class="icon" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M16 3l4 4-4 4" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
          <path d="M20 7H9a4 4 0 0 0-4 4v0" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
          <path d="M8 21l-4-4 4-4" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
          <path d="M4 17h11a4 4 0 0 0 4-4v0" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
        </svg>
      </button>

      <!-- To -->
      <div class="field to">
        <svg class="icon" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M12 21s7-4.6 7-11a7 7 0 1 0-14 0c0 6.4 7 11 7 11Z" stroke="currentColor" stroke-width="2"/>
          <path d="M12 10.5a2 2 0 1 0 0-4 2 2 0 0 0 0 4Z" stroke="currentColor" stroke-width="2"/>
        </svg>
        <div class="meta">
          <div class="label">To</div>
          <input class="input" id="to" placeholder="Search Destinations" name="arrivalDestination" autocomplete="off" />
        </div>
      </div>

      <!-- Depart -->
      <div class="field depart">
        <svg class="icon" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M8 7V5m8 2V5M6 10h12M7 19h10a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2H7a2 2 0 0 0-2 2v9a2 2 0 0 0 2 2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
        </svg>
        <div class="meta">
          <div class="label">Departure</div>
          <input class="input" id="depart" name="departureDate" type="date" />
        </div>
      </div>

      <!-- Return -->
      <div class="field return">
        <svg class="icon" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M8 7V5m8 2V5M6 10h12M7 19h10a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2H7a2 2 0 0 0-2 2v9a2 2 0 0 0 2 2Z" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
        </svg>
        <div class="meta">
          <div class="label">Return</div>
          <input class="input" id="ret" name="returnDate" type="date" />
        </div>
      </div>

      
      <!-- Search -->
      <button class="search-btn" type="submit" title="Search" aria-label="Search flights">
        <svg width="22" height="22" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16Z" stroke="white" stroke-width="2"/>
          <path d="M21 21l-4.3-4.3" stroke="white" stroke-width="2" stroke-linecap="round"/>
        </svg>
      </button>
    </div>
    </form>
    
        <!-- HOTELS fields (City only) -->
    
    <form action="${detailsUrl }", method="post">
    <input type="hidden" name="offerType" value="hotel">
    
        <div class="fields fields--single is-hidden" id="fieldsHotels">
      <div class="field">
        <svg class="icon" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M3 21V8a3 3 0 0 1 3-3h12a3 3 0 0 1 3 3v13" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
          <path d="M7 21V11h10v10" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
          <path d="M8 8h.01M12 8h.01M16 8h.01" stroke="currentColor" stroke-width="3" stroke-linecap="round"/>
        </svg>
        <div class="meta">
          <div class="label">City</div>
          <input class="input" id="hotelCity" name="city" placeholder="Enter city (ex: Marrakech)" autocomplete="off" />
        </div>
      </div>

      <button class="search-btn" type="submit" title="Search" aria-label="Search hotels">
        <svg width="22" height="22" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16Z" stroke="white" stroke-width="2"/>
          <path d="M21 21l-4.3-4.3" stroke="white" stroke-width="2" stroke-linecap="round"/>
        </svg>
      </button>
      
    </div>
    </form>
    

    <!-- TOURIST CIRCUIT fields (Country only) -->
    <form action="${detailsUrl }", method="post">
    <input type="hidden" name="offerType" value="circuit">
    
         <div class="fields fields--single is-hidden" id="fieldsCircuit">
      <div class="field">
        <svg class="icon" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M12 21c4.418 0 8-3.582 8-8s-3.582-8-8-8-8 3.582-8 8 3.582 8 8 8Z" stroke="currentColor" stroke-width="2"/>
          <path d="M4 12h16" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
          <path d="M12 4c2.5 2.7 2.5 12.3 0 16" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
          <path d="M12 4c-2.5 2.7-2.5 12.3 0 16" stroke="currentColor" stroke-width="2" stroke-linecap="round"/>
        </svg>
        <div class="meta">
          <div class="label">Country</div>
          <input name="country" class="input" id="circuitCountry" placeholder="Enter country (ex: Morocco)" autocomplete="off" />
        </div>
      </div>

      <button class="search-btn" type="submit" title="Search" aria-label="Search circuits">
        <svg width="22" height="22" viewBox="0 0 24 24" fill="none" aria-hidden="true">
          <path d="M11 19a8 8 0 1 0 0-16 8 8 0 0 0 0 16Z" stroke="white" stroke-width="2"/>
          <path d="M21 21l-4.3-4.3" stroke="white" stroke-width="2" stroke-linecap="round"/>
        </svg>
      </button>
    </div>
    </form>
    

  </div>
</section>

    </div>
  </main>

  <!-- TOP DEALS -->
<section class="deals" aria-label="Top deals">
  <div class="deals-inner">
    <div class="deals-head">
      <div>
        <h2>Top Deals</h2>
        <p>Hand-picked offers for your next trip — updated daily.</p>
      </div>

      <div class="deals-filters" role="tablist" aria-label="Deals filters">
        <button class="chip active" data-filter="all" aria-selected="true">All</button>
        <button class="chip" data-filter="flights" aria-selected="false">Flights</button>
        <button class="chip" data-filter="hotels" aria-selected="false">Hotels</button>
        <button class="chip" data-filter="trains" aria-selected="false">Trains</button>
      </div>
    </div>

   <div class="deals-slider" id="dealsSlider" aria-label="Deals carousel">
  <div class="deals-track" id="dealsTrack">
  
      <c:if test="${not empty items}">
        <c:forEach items="${items}" var="item">
          
          <%-- Check if item is a Flight --%>
          <c:if test="${item.getClass().getSimpleName() == 'Flight'}">
            <article class="deal-card" data-type="flights">
              <div class="deal-media">
                 <img class="deal-img" src="${not empty item.imageUrl ? item.imageUrl : 'https://picsum.photos/seed/flight/800/500'}" alt="Flight" loading="lazy">
                  <span class="deal-badge">Flight</span>
             </div>
             <div class="deal-body">
                <div class="deal-top"><h3>${item.departureDestination.city} → ${item.arrivalDestination.city}</h3><span class="deal-price">€${item.price}</span></div>
                 <p class="deal-meta">Round trip • ${item.availableSeats} seats available</p>
                 <div class="deal-bottom">
                    <span class="deal-tag">Economy</span>
                    <form action="<c:url value='/FlightDetails' />" method="get" style="display:inline;">
                      <input type="hidden" name="flightId" value="${item.id}" />
                      <button type="submit" class="deal-btn">View deal</button>
                    </form>
                    
                 </div>
              </div>
            </article>
          </c:if>
          
          <%-- Check if item is a Hotel --%>
          <c:if test="${item.getClass().getSimpleName() == 'Hotel'}">
            <article class="deal-card" data-type="hotels">
              <div class="deal-media">
                 <img class="deal-img" src="${not empty item.imageUrl ? item.imageUrl : 'https://picsum.photos/seed/hotel/800/500'}" alt="Hotel" loading="lazy">
                  <span class="deal-badge">Hotel</span>
             </div>
             <div class="deal-body">
                <div class="deal-top"><h3>${item.name}</h3><span class="deal-price">€${item.pricePerNight}/night</span></div>
                 <p class="deal-meta">${item.destination.city} • ${item.availableRooms} rooms available</p>
                 <div class="deal-bottom">
                     <span class="deal-tag">Best Value</span>
                    <form action="<c:url value='/HotelDetails' />" method="get" style="display:inline;">
                      <input type="hidden" name="hotelId" value="${item.id}" />
                      <button type="submit" class="deal-btn">View deal</button>
                    </form>
                 </div>
              </div>
            </article>
          </c:if>
          
          <%-- Check if item is a Circuit --%>
          <c:if test="${item.getClass().getSimpleName() == 'Circuit'}">
            <article class="deal-card" data-type="trains">
              <div class="deal-media">
                 <img class="deal-img" src="${not empty item.imageUrl ? item.imageUrl : 'https://picsum.photos/seed/circuit/800/500'}" alt="Circuit" loading="lazy">
                  <span class="deal-badge">Circuit</span>
             </div>
             <div class="deal-body">
                <div class="deal-top"><h3>${item.name}</h3><span class="deal-price">€${item.price}</span></div>
                 <p class="deal-meta">${item.country} • ${item.duration} days</p>
                 <div class="deal-bottom">
                    <span class="deal-tag">Adventure</span>
                    <form action="<c:url value='/CircuitDetails' />" method="get" style="display:inline;">
                      <input type="hidden" name="circuitId" value="${item.id}" />
                      <button type="submit" class="deal-btn">View deal</button>
                    </form>
                 </div>
              </div>
            </article>
          </c:if>
          
        </c:forEach>
      </c:if>
  </div>
</div>

  </div>
</section>

<!-- WHY CHOOSE US (Figma style) -->
<section class="why2" id="why-us" aria-label="Why you should choose us">
  <div class="why2-inner">

    <header class="why2-head">
      <h2 class="why2-title">
        Why You Should <span class="why2-accent">Choose Us</span>
      </h2>
      <p class="why2-sub">
        You should choose us because we provide the best accommodation and we have sorted all the hotels here based on their quality.
      </p>
    </header>

    <div class="why2-grid">
      <!-- LEFT: points -->
      <div class="why2-left">
        <article class="why2-item">
          <div class="why2-num">01</div>
          <div class="why2-text">
            <h3>We provide the best choice of hotels for you to stay.</h3>
            <p>We always prioritize customer comfort and satisfaction. That’s why we only accept the best hotels.</p>
          </div>
        </article>

        <article class="why2-item">
          <div class="why2-num">02</div>
          <div class="why2-text">
            <h3>Low price with best quality</h3>
            <p>Although the price tends to be cheaper, it will not affect the quality of service, so don’t worry.</p>
          </div>
        </article>

        <article class="why2-item">
          <div class="why2-num">03</div>
          <div class="why2-text">
            <h3>Can refund up to 100%</h3>
            <p>Don’t worry if you suddenly have a problem and want to do a refund, with Trego you can get a full refund.</p>
          </div>
        </article>
      </div>

      <!-- RIGHT: images + bubbles -->
      <div class="why2-right">
        <div class="why2-visual">
          <!-- Big image -->
          <div class="why2-img why2-img--big">
            <img
              src="https://picsum.photos/seed/resort-lux-1/980/720"
              alt="Luxury resort view"
              loading="lazy"
            />
          </div>

          <!-- Small front image -->
          <div class="why2-img why2-img--small">
            <img
              src="https://picsum.photos/seed/resort-lux-2/700/500"
              alt="Pool and palm trees"
              loading="lazy"
            />
          </div>

          <!-- Floating rating bubbles -->
          <div class="why2-bubble why2-bubble--top" role="note" aria-label="User rating">
            <div class="why2-avatar" aria-hidden="true"></div>
            <div class="why2-btxt">
              <strong>Cesar Mario</strong>
              <span>Give rating <b>4.8</b></span>
            </div>
          </div>

          <div class="why2-bubble why2-bubble--mid" role="note" aria-label="User rating">
            <div class="why2-avatar why2-avatar--alt" aria-hidden="true"></div>
            <div class="why2-btxt">
              <strong>Meria Kaythe</strong>
              <span>Give rating <b>4.5</b></span>
            </div>
          </div>

          <div class="why2-bubble why2-bubble--bottom" role="note" aria-label="User rating">
            <div class="why2-avatar why2-avatar--alt2" aria-hidden="true"></div>
            <div class="why2-btxt">
              <strong>Lusia Morry</strong>
              <span>Give rating <b>4.7</b></span>
            </div>
          </div>
        </div>
      </div>
    </div>

  </div>
</section>


<!-- NEWSLETTER -->
<section class="newsletter" aria-label="Newsletter subscribe">
  <div class="newsletter-card">
    <div class="newsletter-content">
      <h2>Subscribe &amp; get 50% off</h2>
      <p>Tried and very reflection is human distribution</p>

      <form class="newsletter-form" action="#" method="post">
        <span class="newsletter-icon" aria-hidden="true">
          <!-- Mail icon (SVG) -->
          <svg width="22" height="22" viewBox="0 0 24 24" fill="none">
            <path d="M4 6.5h16v11H4v-11Z" stroke="currentColor" stroke-width="1.8" stroke-linejoin="round"/>
            <path d="M4.5 7l7.5 6 7.5-6" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"/>
          </svg>
        </span>

        <input
          class="newsletter-input"
          type="email"
          name="email"
          placeholder="Enter your Email"
          autocomplete="email"
          required
        />

        <button class="newsletter-btn" type="submit">Subcribe Now</button>
      </form>
    </div>
  </div>
</section>

  <%@ include file="footer.jsp" %>

  <script src="${pageContext.request.contextPath}/scripts/home.js"></script>
</body>
</html>