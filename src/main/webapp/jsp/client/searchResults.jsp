<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego – Available Flights</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/search.css">
</head>

<body>

  <%@ include file="header.jsp" %>
  <!-- RESULTS PAGE -->
  <main class="rpage" aria-label="Flight results page">
    <div class="rwrap">

      <!-- LEFT PANEL -->
      <aside class="rleft" aria-label="Filters">
        <div class="rcard rcard--mini">
          <div class="rrow">
            <div class="rrow-left">
              <span class="ricon" aria-hidden="true">⏱</span>
              <span class="rlabel">Time Remaining</span>
            </div>
            <span class="rtime">25:00</span>
          </div>
        </div>

        <div class="rcard">
          <div class="rhead">
            <div class="rhead-left">
              <span class="ricon spark" aria-hidden="true">✦</span>
              <strong>Smart Filters</strong>
              <span class="info" title="Tips">i</span>
            </div>
          </div>

          <div class="smartbox">
            <p class="hint">e.g: What are you looking for?</p>
            <p class="hint2">Try something like: I want to see flights with no layover under $300.</p>
          </div>

          <button class="rbtn" type="button">Filter flights</button>
        </div>
      </aside>

      <!-- RIGHT CONTENT -->
      <section class="rright" aria-label="Available flights">
        <div class="rtop">
          <h1 class="rtitle">154 Available Flights</h1>
          <div class="rnote">Price Includes VAT &amp; Tax</div>
        </div>

        <!-- Tabs row -->
        <div class="rtabs" role="tablist" aria-label="Sort tabs">
          <button class="rtab active" aria-selected="true">
            <span class="t1">Recommended</span>
            <span class="t2">For you</span>
          </button>
          <button class="rtab" aria-selected="false">
            <span class="t1">Nonstop</span>
            <span class="t2">1,425</span>
          </button>
          <button class="rtab" aria-selected="false">
            <span class="t1">Fastest</span>
            <span class="t2">1h 50min</span>
          </button>
          <button class="rtab" aria-selected="false">
            <span class="t1">Earliest</span>
            <span class="t2">07:00 AM</span>
          </button>
          <button class="rtab" aria-selected="false">
            <span class="t1">Cheapest</span>
            <span class="t2">8,457</span>
          </button>
        </div>
        
        <c:url var="detailsUrl" value="/traveler-servlet"></c:url>
  
        <c:choose>
             <c:when test="${not empty flights}">
    <div class="olist">
       <c:forEach items="${flights}" var="flight">
  <article class="offer">
    <div class="omain">
      <div class="air">
        <div class="logo red">✈</div>
        <div class="airtxt">
          <div class="route">${flight.getDepartureDestination().getCity()} - ${flight.getArrivalDestination().getCity()}</div>
          <div class="airname">Flight <span>•</span> 2h 15 min</div>
        </div>
      </div>

      <div class="ocol">
        <b><fmt:formatDate value="${flight.getDepartureDate()}" pattern="h:mm a" /></b>
        <small><fmt:formatDate value="${flight.getDepartureDate()}" pattern="d MMM, EEEE" /><br>${flight.getDepartureDestination().getCity()}</small>
      </div>

      <div class="ocol">
        <b><fmt:formatDate value="${flight.getDepartureDate()}" pattern="h:mm a" /></b>
        <small><fmt:formatDate value="${flight.getDepartureDate()}" pattern="d MMM, EEEE" /><br>${flight.getArrivalDestination().getCity()}</small>
      </div>

      <div class="ocol">
        <b>NON-STOP</b>
        <small>${flight.getArrivalDestination().getCountry()}</small>
      </div>

      <div class="oprice">
        <div class="money">
          <div class="val">$${flight.getPrice()}</div>
          <small>Round-trip</small>
        </div>
        <form action="${detailsUrl}" method="get">
          <input type="hidden" name="reservationType" value="flight" />
          <input type="hidden" name="offerId" value="${flight.getId()}" />
          <button type="submit" class="sel">Order</button>
        </form>
      </div>
    </div>
  </article>
</c:forEach>
    </div>
</c:when>
             <c:when test="${not empty hotels}">
                  <div class="olist">
           <c:forEach items="${hotels}" var="hotel">
  <article class="offer">
    <div class="omain">
      <div class="air">
        <div class="logo red">🏨</div>
        <div class="airtxt">
          <div class="route">${hotel.getName()}</div>
          <div class="airname">${hotel.getDestination().getCity()} <span>•</span> ${hotel.getAvailableRooms()} rooms</div>
        </div>
      </div>

      <div class="ocol">
        <b>Check-in</b>
        <small>Flexible<br>${hotel.getDestination().getCity()}</small>
      </div>

      <div class="ocol">
        <b>Check-out</b>
        <small>Flexible<br>${hotel.getDestination().getCity()}</small>
      </div>

      <div class="ocol">
        <b>HOTEL</b>
        <small>${hotel.getDestination().getCountry()}</small>
      </div>

      <div class="oprice">
        <div class="money">
          <div class="val">$${hotel.getPricePerNight()}</div>
          <small>Per night</small>
        </div>
        <form action="${detailsUrl}" method="get">
          <input type="hidden" name="reservationType" value="hotel" />
          <input type="hidden" name="offerId" value="${hotel.getId()}" />
          <button type="submit" class="sel">Order</button>
        </form>
      </div>
    </div>
  </article>
</c:forEach>
        </div>
             </c:when>
             <c:when test="${not empty circuits}">
                  <div class="olist">
           <c:forEach items="${circuits}" var="circuit">
  <article class="offer">
    <div class="omain">
      <div class="air">
        <div class="logo red">🗺️</div>
        <div class="airtxt">
          <div class="route">${circuit.getName()}</div>
          <div class="airname">${circuit.getCountry()} <span>•</span> ${circuit.getDuration()} days</div>
        </div>
      </div>

      <div class="ocol">
        <b>Start</b>
        <small><fmt:formatDate value="${circuit.getStartDate()}" pattern="d MMM, EEEE" /><br>${circuit.getCountry()}</small>
      </div>

      <div class="ocol">
        <b>Duration</b>
        <small>${circuit.getDuration()} days<br>${circuit.getCountry()}</small>
      </div>

      <div class="ocol">
        <b>CIRCUIT</b>
        <small>${circuit.getDuration()}D</small>
      </div>

      <div class="oprice">
        <div class="money">
          <div class="val">$${circuit.getPrice()}</div>
          <small>Total price</small>
        </div>
        <form action="${detailsUrl}" method="get">
          <input type="hidden" name="reservationType" value="circuit" />
          <input type="hidden" name="offerId" value="${circuit.getId()}" />
          <button type="submit" class="sel">Order</button>
        </form>
      </div>
    </div>
  </article>
</c:forEach>
          
        </div>
             </c:when>
             <c:otherwise>
                  <h2>No offers available</h2>
            </c:otherwise>
</c:choose>

      </section>

    </div>
  </main>

  <%@ include file="footer.jsp" %>
</body>
</html>