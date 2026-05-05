<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Traveller Details</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/traveller-details.css">
</head>

<body>
    <%@ include file="header.jsp" %>
  <!-- Top Progress Bar -->
  <header class="topbar" aria-label="Checkout progress">
    <div class="topbar-inner">

      <div class="timebox" aria-label="Time remaining">
        <div class="timebox-left">
          <span class="ic" aria-hidden="true">⏱</span>
          <span class="timebox-label">Time Remaining</span>
        </div>
        <strong class="timebox-value">25:00</strong>
      </div>

      <nav class="steps" aria-label="Steps">
        <div class="step done">
          <span class="dot">1</span>
          <span class="txt">Payment Option</span>
        </div>
        <span class="arrow" aria-hidden="true">→</span>
        <div class="step active">
          <span class="dot">2</span>
          <span class="txt">Traveller Details</span>
        </div>
        <span class="arrow" aria-hidden="true">→</span>
        <div class="step">
          <span class="dot">3</span>
          <span class="txt">Review &amp; Payment</span>
        </div>
      </nav>

      <div class="topbar-spacer" aria-hidden="true"></div>
    </div>
  </header>

  <!-- Page -->
  <main class="page">
    <div class="page-inner">

      <!-- Title row -->
      <div class="page-head">
        <a class="back" href="results.html" aria-label="Back to results">
          <span aria-hidden="true">←</span>
        </a>
        <h1 class="h1">Traveller Details</h1>
        <div class="hint">Price Includes VAT &amp; Tax</div>
      </div>

      <div class="grid">
        <!-- LEFT: Form -->
        <section class="card card-form" aria-label="Traveller form">
          <div class="card-pad">

              <label class="upload" tabindex="0">
                <input class="upload-input" type="file" />
                <span class="upload-ic" aria-hidden="true">⤒</span>
                <span class="upload-txt">Upload your Passport</span>
              </label>
           

            <div class="divider">
              <span>Enter traveller details below</span>
            </div>
            
            <c:choose>
              <c:when test="${reservationType == 'flight'}">
                <c:url var="detailsUrl" value="/FlightReservationServlet"></c:url>
              </c:when>
              <c:when test="${reservationType == 'hotel'}">
                <c:url var="detailsUrl" value="/HotelReservationServlet"></c:url>
              </c:when>
              <c:when test="${reservationType == 'package'}">
                <c:url var="detailsUrl" value="/CircuitReservationServlet"></c:url>
              </c:when>
              <c:otherwise>
                <c:url var="detailsUrl" value="/CircuitReservationServlet"></c:url>
              </c:otherwise>
            </c:choose>
            
            <!-- Debug info (remove after testing) -->
            <!-- Reservation Type: ${reservationType} -->
            <!-- Offer ID: ${offerId} -->
            <!-- Form Action: ${detailsUrl} -->
            
            <form class="form" action="${detailsUrl}" method="post">
            <c:choose>
              <c:when test="${reservationType == 'flight'}">
                <input type="hidden" name="flightId" value="${offerId}" />
              </c:when>
              <c:when test="${reservationType == 'hotel'}">
                <input type="hidden" name="hotelId" value="${offerId}" />
              </c:when>
              <c:when test="${reservationType == 'circuit'}">
                <input type="hidden" name="circuitId" value="${offerId}" />
              </c:when>
            </c:choose>
              <div class="fields">
                <div class="field">
                  <label>First Name <span class="req">*</span></label>
                  <input name="passengerFirstName" type="text" placeholder="Enter your first name" />
                </div>

                <div class="field">
                  <label>Last Name <span class="req">*</span></label>
                  <input name="passengerLastName" type="text" placeholder="Enter your last name" />
                </div>



                <div class="field">
                  <label>Phone Number</label>
                  <input name="passengerPhoneNumber" type="tel" placeholder="Enter your number" />
                </div>

                <div class="field">
                  <label>Email <span class="req">*</span></label>
                  <input name="passengerEmail" type="email" placeholder="Enter your email" />
                </div>

              </div>

              


<!-- PAYMENT METHOD -->
<div class="subhead">
  <h2>Payment Method</h2>
  <p>Choose how you’d like to pay. Your details are encrypted and secure.</p>
</div>

<div class="pay">
  <!-- Method tabs -->
 <div class="pay-tabs pay-tabs--logos" role="tablist" aria-label="Payment methods">
  <button class="pay-tab pay-tab--logo is-active" type="button" data-pay="card" aria-selected="true">
    <img
      class="pay-logo"
      src="https://t4.ftcdn.net/jpg/04/06/75/39/360_F_406753914_SFSBhjhp6kbHblNiUFZ1MXHcuEKe7e7P.jpg"
      alt="Pay by Credit Card"
      loading="lazy"
    />
  </button>

  <button class="pay-tab pay-tab--logo" type="button" data-pay="paypal" aria-selected="false">
    <img
      class="pay-logo"
      src="https://imagedelivery.net/6Fk5TIReezmxFLHacB1A6g/07cca6d5-772f-470e-066c-9f2340c96800/public"
      alt="Pay with PayPal"
      loading="lazy"
    />
  </button>
</div>


  <!-- CARD FORM -->
  <div class="pay-panel" data-panel="card">
    <div class="fields">
      <div class="field">
        <label>Cardholder Name <span class="req">*</span></label>
        <input name="cardHolderName" type="text" placeholder="Name on card" />
      </div>

      <div class="field">
        <label>Card Number <span class="req">*</span></label>
        <input type="text" inputmode="numeric" placeholder="1234 5678 9012 3456" />
      </div>

      <div class="field">
        <label>Expiry Date <span class="req">*</span></label>
        <input  type="text" inputmode="numeric" placeholder="MM / YY" />
      </div>

      <div class="field">
        <label>CVV <span class="req">*</span></label>
        <input type="password" inputmode="numeric" placeholder="123" />
      </div>

    </div>

    <div class="pay-hint">
      <span class="pay-lock">🔒</span>
      Payments are protected with secure encryption.
    </div>
  </div>

  <!-- PAYPAL FORM -->
  <div class="pay-panel is-hidden" data-panel="paypal">
    <div class="paypal-box">
   
      <p class="paypal-text">
        You’ll be redirected to PayPal to complete your payment securely.
      </p>

      <div class="fields">
        <div class="field">
          <label>PayPal Email <span class="req">*</span></label>
          <input type="email" placeholder="you@email.com" />
        </div>

        <div class="field">
          <label>Phone (optional)</label>
          <input type="tel" placeholder="+212 ..." />
        </div>
      </div>

      <div class="pay-hint">
        <span class="pay-lock">🔒</span>
        No card details are stored on our website.
      </div>
    </div>
  </div>
</div>


              <div class="form-actions">
                <button class="btn-primary" type="submit">Pay Now</button>
              </div>
            </form>

          </div>
        </section>

        <!-- RIGHT: Summary -->
        <aside class="card card-summary" aria-label="Price summary">
          <div class="card-pad">
            <div class="trip">
              <div class="trip-left">
                <div class="airline-logo" aria-hidden="true">
                  <span class="plane">✈</span>
                </div>
                <div class="trip-meta">
                  <div class="trip-route">DAC <span class="swap">⇄</span> CXB</div>
                  <div class="trip-sub">Round Trip • 10 Nov - 12 Nov</div>
                </div>
              </div>
              <button class="btn-small" type="button">Details</button>
            </div>

            <div class="sum-list" role="list">
              <div class="sum-row" role="listitem">
                <div class="sum-label">
                  <span class="sum-ic" aria-hidden="true">✈</span>
                  <span>Air Fare</span>
                </div>
                <strong>$765 USD</strong>
              </div>

              <div class="sum-sub">
                <div class="sum-mini">
                  <span>1 X BaseFare (Adult)</span>
                  <span>$706 USD</span>
                </div>
                <div class="sum-mini">
                  <span>1 X Tax (Adult)</span>
                  <span>$59 USD</span>
                </div>
              </div>

              <div class="sum-row warn" role="listitem">
                <div class="sum-label">
                  <span class="sum-ic" aria-hidden="true">🏷</span>
                  <span>Discount Availed</span>
                </div>
                <strong>- $87 USD</strong>
              </div>

              <div class="sum-row" role="listitem">
                <div class="sum-label">
                  <span class="sum-ic" aria-hidden="true">🧾</span>
                  <span>Convenience Fee</span>
                </div>
                <strong>+ $5 USD</strong>
              </div>

              <div class="sum-total">
                <span>Total price</span>
                <strong>$765 USD</strong>
              </div>
            </div>

            <div class="summary-actions">
              <button class="btn-primary full" type="button">Pay Now</button>
              <p class="fine">
                By continuing, you agree to our Terms &amp; Conditions and Privacy Policy.
              </p>
            </div>
          </div>
        </aside>
      </div>

    </div>
  </main>

    <%@ include file="footer.jsp" %>
  <script src="${pageContext.request.contextPath}/scripts/traveller-details.js"></script>


</body>
</html>