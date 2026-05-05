console.log("=== LOGIN.JS FILE LOADED ===");

document.addEventListener("DOMContentLoaded", function () {
  console.log("=== DOMContentLoaded FIRED ===");
  
  // ========================================
  // ----- AUTH SWITCH (PRIORITAIRE) -----
  // ========================================
  const loginView = document.getElementById("loginView");
  const registerView = document.getElementById("registerView");
  const goRegister = document.getElementById("goRegister");
  const goLogin = document.getElementById("goLogin");
  const modePill = document.getElementById("modePill");

  console.log("Auth elements:", {
    loginView: loginView,
    registerView: registerView,
    goRegister: goRegister,
    goLogin: goLogin,
    modePill: modePill
  });

  function show(view) {
    console.log(">>> Switching to view:", view);
    const isRegister = view === "register";
    
    if (loginView && registerView) {
      // Retirer is-active de tous les views
      loginView.classList.remove("is-active");
      registerView.classList.remove("is-active");
      
      // Forcer le display avec style inline aussi
      loginView.style.display = "none";
      registerView.style.display = "none";
      
      // Ajouter is-active au view approprié
      if (isRegister) {
        registerView.classList.add("is-active");
        registerView.style.display = "block";
      } else {
        loginView.classList.add("is-active");
        loginView.style.display = "block";
      }
      
      console.log("Login view classes:", loginView.className);
      console.log("Login view display:", loginView.style.display);
      console.log("Register view classes:", registerView.className);
      console.log("Register view display:", registerView.style.display);
    } else {
      console.error("Views not found!", {loginView, registerView});
    }
    
    if (modePill) {
      modePill.textContent = isRegister ? "Sign in" : "Sign up";
    }
  }

  if (goRegister) {
    console.log("Setting up goRegister click handler");
    goRegister.addEventListener("click", function(e) {
      e.preventDefault();
      console.log(">>> GO TO REGISTER CLICKED <<<");
      show("register");
      return false;
    });
  } else {
    console.error("goRegister NOT FOUND!");
  }

  if (goLogin) {
    console.log("Setting up goLogin click handler");
    goLogin.addEventListener("click", function(e) {
      e.preventDefault();
      console.log(">>> GO TO LOGIN CLICKED <<<");
      show("login");
      return false;
    });
  } else {
    console.error("goLogin NOT FOUND!");
  }

  // optional: clicking the pill toggles too
  if (modePill) {
    modePill.addEventListener("click", function() {
      const isRegisterOpen = registerView && registerView.classList.contains("is-active");
      console.log("Pill clicked, isRegisterOpen:", isRegisterOpen);
      show(isRegisterOpen ? "login" : "register");
    });
  }

  // Initialize default view
  show("login");
  console.log("=== AUTH INITIALIZATION COMPLETE ===");
  
  // ========================================
  // ----- SLIDER -----
  // ========================================
  const slides = Array.from(document.querySelectorAll(".slide"));
  const dots = Array.from(document.querySelectorAll(".dot"));
  let idx = 0;
  let timer = null;

  function setActive(i) {
    idx = (i + slides.length) % slides.length;

    slides.forEach((s, k) => {
      const active = k === idx;
      s.classList.toggle("is-active", active);
      s.setAttribute("aria-hidden", active ? "false" : "true");
    });

    dots.forEach((d, k) => d.classList.toggle("is-active", k === idx));
  }

  function start() {
    stop();
    timer = setInterval(() => setActive(idx + 1), 4500);
  }
  function stop() {
    if (timer) clearInterval(timer);
    timer = null;
  }

  dots.forEach(d => {
    d.addEventListener("click", () => {
      setActive(Number(d.dataset.go || 0));
      start();
    });
  });

  const slider = document.getElementById("slider");
  if (slider) {
    slider.addEventListener("mouseenter", stop);
    slider.addEventListener("mouseleave", start);
  }

  setActive(0);
  start();

  // ========================================
  // ----- PASSWORD TOGGLES -----
  // ========================================
  function bindToggle(btnId, inputId) {
    const btn = document.getElementById(btnId);
    const input = document.getElementById(inputId);
    if (!btn || !input) return;

    btn.addEventListener("click", () => {
      const hidden = input.type === "password";
      input.type = hidden ? "text" : "password";
      btn.setAttribute("aria-label", hidden ? "Hide password" : "Show password");
    });
  }

  bindToggle("toggleLoginPass", "loginPassword");
  bindToggle("toggleRegPass", "regPassword");

  console.log("=== ALL INITIALIZATION COMPLETE ===");
});