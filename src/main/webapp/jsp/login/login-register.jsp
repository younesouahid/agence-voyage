<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width,initial-scale=1" />
  <title>Trego — Login</title>
  <link rel="stylesheet" 
      href="${pageContext.request.contextPath}/css/login.css?v=11">
</head>

<body>
 <c:if test="${not empty errorMessage}">
    <div class="error-message">
        ${errorMessage}
    </div>
 </c:if>
  <div class="bg"></div>

  <main class="auth-wrap" aria-label="Login page">
    <section class="auth-card">

      <!-- LEFT: SLIDER -->
      <aside class="auth-left" aria-label="Travel inspiration slider">
        <div class="left-top">
          <div class="brand">
            <div class="brand-ic" aria-hidden="true">
              <svg viewBox="0 0 24 24" fill="none">
                <path d="M4 10.5 12 4l8 6.5V20a2 2 0 0 1-2 2h-4v-6H10v6H6a2 2 0 0 1-2-2v-9.5Z"
                  stroke="currentColor" stroke-width="2" stroke-linejoin="round"/>
              </svg>
            </div>
            <span class="brand-name">Trego</span>
          </div>
        </div>

        <div class="slider" id="slider">
          <div class="slide is-active" aria-hidden="false">
            <img class="slide-img" src="https://picsum.photos/seed/trip1/1400/900" alt="Travel inspiration image 1">
            <div class="slide-overlay"></div>
            <div class="slide-content">
              <h2 class="slide-title">Your Trip Starts Here</h2>
              <p class="slide-sub">Get inspired for your next trip</p>
            </div>
          </div>

          <div class="slide" aria-hidden="true">
            <img class="slide-img" src="https://picsum.photos/seed/trip2/1400/900" alt="Travel inspiration image 2">
            <div class="slide-overlay"></div>
            <div class="slide-content">
              <h2 class="slide-title">Get inspired for your next trip</h2>
              <p class="slide-sub">Discover places you’ll love</p>
            </div>
          </div>

          <div class="slide" aria-hidden="true">
            <img class="slide-img" src="https://picsum.photos/seed/trip3/1400/900" alt="Travel inspiration image 3">
            <div class="slide-overlay"></div>
            <div class="slide-content">
              <h2 class="slide-title">See the world differently!</h2>
              <p class="slide-sub">New experiences, new memories</p>
            </div>
          </div>

          <div class="dots" role="tablist" aria-label="Slider dots">
            <button class="dot is-active" type="button" data-go="0" aria-label="Slide 1"></button>
            <button class="dot" type="button" data-go="1" aria-label="Slide 2"></button>
            <button class="dot" type="button" data-go="2" aria-label="Slide 3"></button>
          </div>
        </div>
      </aside>

      <!-- RIGHT: AUTH -->
      <section class="auth-right" aria-label="Auth forms">
        <div class="right-top">
          <button class="pill-btn" id="modePill" type="button">Sign in</button>
        </div>

        <div class="form-wrap">
          <!-- LOGIN VIEW -->
          <div class="view is-active" id="loginView">
            <h1 class="title">Welcome Back!</h1>
            <p class="subtitle">Sign in your account</p>

            <form action="<c:url value="/LoginServlet" />" method="post" class="form" id="loginForm" autocomplete="on">
              <div class="field">
                <label for="loginEmail">Your Email</label>
                <input id="loginEmail" name="email" type="email" placeholder="name@email.com" required />
              </div>

              <div class="field">
                <label for="loginPassword">Password</label>
                <div class="pass-wrap">
                  <input id="loginPassword" name="password" type="password" placeholder="••••••••" required />
                  <button class="eye" id="toggleLoginPass" type="button" aria-label="Show password">
                    <svg viewBox="0 0 24 24" fill="none">
                      <path d="M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7S2 12 2 12Z" stroke="currentColor" stroke-width="2"/>
                      <path d="M12 15a3 3 0 1 0 0-6 3 3 0 0 0 0 6Z" stroke="currentColor" stroke-width="2"/>
                    </svg>
                  </button>
                </div>
              </div>

              <div class="row">
                <label class="check">
                  <input type="checkbox" />
                  <span>Remember Me</span>
                </label>
                <a class="link" href="#">Forgot Password?</a>
              </div>

              <button class="primary" type="submit">Login</button>

              <div class="divider"><span>
                Don’t have any account?</span></div>

            

              <p class="foot">
                <a class="link strong" href="javascript:void(0);" id="goRegister">Register</a>
              </p>
            </form>
          </div>

          <!-- REGISTER VIEW -->
          <div class="view" id="registerView">
            <h1 class="title">Create your account</h1>
            <p class="subtitle">Join Trego in less than a minute</p>

            <form action="<c:url value="/RegisterServlet" />" method="post" class="form" id="registerForm" autocomplete="on">
              <div class="field two">
                <div>
                  <label for="regFirstName">First Name</label>
                  <input id="regFirstName" name="firstName" type="text" placeholder="Zakaria" required />
                </div>
                <div>
                  <label for="regLastName">Last Name</label>
                  <input id="regLastName" name="lastName" type="text" placeholder="Kaoukab" required />
                </div>
              </div>

              <div class="field">
                <label for="regEmail">Email</label>
                <input id="regEmail" name="email" type="email" placeholder="name@email.com" required />
              </div>

              <div class="field">
                <label for="regPhone">Phone Number</label>
                <input id="regPhone" name="phoneNumber" type="text" placeholder="+212..." required />
              </div>

              <div class="field">
                <label for="regPassword">Password</label>
                <div class="pass-wrap">
                  <input id="regPassword" name="password" type="password" placeholder="••••••••" required />
                  <button class="eye" id="toggleRegPass" type="button" aria-label="Show password">
                    <svg viewBox="0 0 24 24" fill="none">
                      <path d="M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7S2 12 2 12Z" stroke="currentColor" stroke-width="2"/>
                      <path d="M12 15a3 3 0 1 0 0-6 3 3 0 0 0 0 6Z" stroke="currentColor" stroke-width="2"/>
                    </svg>
                  </button>
                </div>
              </div>

              <button class="primary" type="submit">Create account</button>

              <p class="foot">
                Already have an account?
                <a class="link strong" href="javascript:void(0);" id="goLogin">Back to Login</a>
              </p>
            </form>
          </div>
        </div>
      </section>

    </section>
  </main>

<script>
// Slider + auth switch + password toggles
(function () {
  // ----- SLIDER -----
  var slides = document.querySelectorAll(".slide");
  var dots = document.querySelectorAll(".dot");
  var idx = 0;
  var timer = null;

  function setActive(i) {
    idx = (i + slides.length) % slides.length;
    for (var k = 0; k < slides.length; k++) {
      var active = k === idx;
      slides[k].classList.toggle("is-active", active);
      slides[k].setAttribute("aria-hidden", active ? "false" : "true");
    }
    for (var k = 0; k < dots.length; k++) {
      dots[k].classList.toggle("is-active", k === idx);
    }
  }

  function start() {
    stop();
    timer = setInterval(function() { setActive(idx + 1); }, 4500);
  }
  function stop() {
    if (timer) clearInterval(timer);
    timer = null;
  }

  for (var i = 0; i < dots.length; i++) {
    (function(d) {
      d.addEventListener("click", function() {
        setActive(Number(d.dataset.go || 0));
        start();
      });
    })(dots[i]);
  }

  var slider = document.getElementById("slider");
  if (slider) {
    slider.addEventListener("mouseenter", stop);
    slider.addEventListener("mouseleave", start);
  }

  setActive(0);
  start();

  // ----- AUTH SWITCH (LOGIN <-> REGISTER) -----
  var loginView = document.getElementById("loginView");
  var registerView = document.getElementById("registerView");
  var goRegister = document.getElementById("goRegister");
  var goLogin = document.getElementById("goLogin");
  var modePill = document.getElementById("modePill");

  function show(view) {
    var isRegister = view === "register";
    if (loginView) {
      loginView.style.display = isRegister ? "none" : "block";
      loginView.classList.toggle("is-active", !isRegister);
    }
    if (registerView) {
      registerView.style.display = isRegister ? "block" : "none";
      registerView.classList.toggle("is-active", isRegister);
    }
    if (modePill) {
      modePill.textContent = isRegister ? "Sign in" : "Sign up";
    }
  }

  if (goRegister) {
    goRegister.addEventListener("click", function(e) {
      e.preventDefault();
      show("register");
    });
  }

  if (goLogin) {
    goLogin.addEventListener("click", function(e) {
      e.preventDefault();
      show("login");
    });
  }

  if (modePill) {
    modePill.addEventListener("click", function() {
      var isRegisterOpen = registerView && registerView.classList.contains("is-active");
      show(isRegisterOpen ? "login" : "register");
    });
  }

  // ----- PASSWORD TOGGLES -----
  function bindToggle(btnId, inputId) {
    var btn = document.getElementById(btnId);
    var input = document.getElementById(inputId);
    if (!btn || !input) return;

    btn.addEventListener("click", function() {
      var hidden = input.type === "password";
      input.type = hidden ? "text" : "password";
      btn.setAttribute("aria-label", hidden ? "Hide password" : "Show password");
    });
  }

  bindToggle("toggleLoginPass", "loginPassword");
  bindToggle("toggleRegPass", "regPassword");

  // default view
  show("login");
})();
</script>
</body>
</html>