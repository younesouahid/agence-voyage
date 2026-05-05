// Slider + auth switch + password toggles (no backend logic)

(function () {
  // ----- SLIDER -----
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

  // ----- AUTH SWITCH (LOGIN <-> REGISTER) -----
  const loginView = document.getElementById("loginView");
  const registerView = document.getElementById("registerView");
  const goRegister = document.getElementById("goRegister");
  const goLogin = document.getElementById("goLogin");
  const modePill = document.getElementById("modePill");

  function show(view) {
    const isRegister = view === "register";
    loginView.classList.toggle("is-active", !isRegister);
    registerView.classList.toggle("is-active", isRegister);
    modePill.textContent = isRegister ? "Sign in" : "Sign up";
  }

  goRegister?.addEventListener("click", (e) => {
    e.preventDefault();
    show("register");
  });

  goLogin?.addEventListener("click", (e) => {
    e.preventDefault();
    show("login");
  });

  // optional: clicking the pill toggles too
  modePill?.addEventListener("click", () => {
    const isRegisterOpen = registerView.classList.contains("is-active");
    show(isRegisterOpen ? "login" : "register");
  });

  // ----- PASSWORD TOGGLES -----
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

  // Prevent real submit (UI only)
  document.getElementById("loginForm")?.addEventListener("submit", (e) => e.preventDefault());
  document.getElementById("registerForm")?.addEventListener("submit", (e) => e.preventDefault());

  // default view
  show("login");
})();