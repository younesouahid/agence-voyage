// ===== Tabs (Flights / Hotels / Tourist Circuit) =====
const tabs = document.querySelectorAll(".tab");
let activeTab = "flights";

const fieldsFlights = document.getElementById("fieldsFlights");
const fieldsHotels  = document.getElementById("fieldsHotels");
const fieldsCircuit = document.getElementById("fieldsCircuit");
const cardTop       = document.getElementById("cardTop");
const heroTitle     = document.getElementById("heroTitle");

function setMode(mode){
  activeTab = mode;

  // show/hide correct fields
  fieldsFlights.classList.toggle("is-hidden", mode !== "flights");
  fieldsHotels.classList.toggle("is-hidden", mode !== "hotels");
  fieldsCircuit.classList.toggle("is-hidden", mode !== "circuit");

  // show trip/cabin only for flights
  cardTop.classList.toggle("is-hidden", mode !== "flights");

  // update title
  if (mode === "flights") heroTitle.textContent = "Search flights instantly";
  if (mode === "hotels") heroTitle.textContent  = "Find hotels by city";
  if (mode === "circuit") heroTitle.textContent = "Explore tourist circuits by country";

  // close travelers dropdown when leaving flights
  const travPanel = document.getElementById("travPanel");
  if (travPanel) travPanel.classList.remove("open");

  // sync return date only when in flights
  if (mode === "flights") syncTripUI();
}


tabs.forEach(btn => {
  btn.addEventListener("click", () => {
    tabs.forEach(b => {
      b.classList.remove("active");
      b.setAttribute("aria-selected", "false");
    });

    btn.classList.add("active");
    btn.setAttribute("aria-selected", "true");

    setMode(btn.dataset.tab);
  });
});

// init
setMode("flights");


// ===== Swap From/To =====
const fromEl = document.getElementById("from");
const toEl = document.getElementById("to");

document.getElementById("swapBtn").addEventListener("click", () => {
  const tmp = fromEl.value;
  fromEl.value = toEl.value;
  toEl.value = tmp;
});

// ===== Trip type: disable return date if one-way =====
const tripRadios = document.querySelectorAll('input[name="trip"]');
const returnInput = document.getElementById("ret");

function syncTripUI() {
  const type = document.querySelector('input[name="trip"]:checked')?.value;
  const isOneWay = (type === "oneway");
  returnInput.disabled = isOneWay;
  returnInput.style.opacity = isOneWay ? ".55" : "1";
  returnInput.closest(".field").style.pointerEvents = isOneWay ? "none" : "auto";
}
tripRadios.forEach(r => r.addEventListener("change", syncTripUI));
syncTripUI();

// ===== Travelers popover =====
const travInput = document.getElementById("travInput");
const travPanel = document.getElementById("travPanel");
const travPopover = document.getElementById("travPopover");

const state = { adults: 1, children: 0, infants: 0 };

function renderTravelers(){
  document.getElementById("adultsCount").textContent = state.adults;
  document.getElementById("childrenCount").textContent = state.children;
  document.getElementById("infantsCount").textContent = state.infants;

  const total = state.adults + state.children + state.infants;
  travInput.value = total + (total === 1 ? " traveler" : " travelers");
}

travPopover.addEventListener("click", (e) => {
  if (e.target.closest(".btn-icon")) return;
  travPanel.classList.toggle("open");
});

document.addEventListener("click", (e) => {
  if (!travPopover.contains(e.target)) travPanel.classList.remove("open");
});

travPanel.addEventListener("click", (e) => {
  const incKey = e.target.getAttribute("data-inc");
  const decKey = e.target.getAttribute("data-dec");

  if (incKey){
    state[incKey] = Math.min(9, state[incKey] + 1);
    if (incKey === "adults" && state.infants > state.adults) state.infants = state.adults;
    renderTravelers();
  }
  if (decKey){
    state[decKey] = Math.max(decKey === "adults" ? 1 : 0, state[decKey] - 1);
    if (state.infants > state.adults) state.infants = state.adults;
    renderTravelers();
  }
});

renderTravelers();



// ===== Top Deals: Carousel by groups + filter =====
const chips = document.querySelectorAll(".chip");
const dealsSlider = document.getElementById("dealsSlider");
const dealsTrack  = document.getElementById("dealsTrack");

let autoplayTimer = null;
let currentIndex = 0;

function getCards() {
  return Array.from(dealsTrack.querySelectorAll(".deal-card:not(.hidden)"));
}

function getPerView() {
  return parseInt(getComputedStyle(dealsSlider).getPropertyValue("--per-view")) || 4;
}

function layoutCarousel(resetIndex = true) {
  const cards = getCards();
  const perView = getPerView();

  // reset index when filter changes or resize
  if (resetIndex) currentIndex = 0;

  // move track to the first "page"
  dealsTrack.classList.add("animating");
  dealsTrack.style.transform = `translateX(0px)`;

  // if not enough cards to slide, stop autoplay
  if (cards.length <= perView) stopAutoplay();
  else startAutoplay();
}

function slideNextGroup() {
  const cards = getCards();
  const perView = getPerView();
  if (cards.length <= perView) return;

  const cardWidth = cards[0].getBoundingClientRect().width;
  const gap = parseFloat(getComputedStyle(dealsTrack).gap) || 16;

  const step = perView; // slide by group
  const maxIndex = Math.max(0, cards.length - perView);

  // next page
  currentIndex += step;

  // loop back
  if (currentIndex > maxIndex) currentIndex = 0;

  const x = (cardWidth + gap) * currentIndex;

  dealsTrack.classList.add("animating");
  dealsTrack.style.transform = `translateX(-${x}px)`;
}

function startAutoplay() {
  stopAutoplay();
  autoplayTimer = setInterval(slideNextGroup, 8000); // speed (ms)
}

function stopAutoplay() {
  if (autoplayTimer) clearInterval(autoplayTimer);
  autoplayTimer = null;
}

// Pause on hover (premium UX)
dealsSlider.addEventListener("mouseenter", stopAutoplay);
dealsSlider.addEventListener("mouseleave", startAutoplay);

// Filter
function applyDealsFilter(filter) {
  const allCards = Array.from(dealsTrack.querySelectorAll(".deal-card"));
  allCards.forEach(card => {
    const type = card.dataset.type;
    const show = (filter === "all" || type === filter);
    card.classList.toggle("hidden", !show);
  });

  // reset carousel to first page after filter
  layoutCarousel(true);
}

chips.forEach(chip => {
  chip.addEventListener("click", () => {
    chips.forEach(c => {
      c.classList.remove("active");
      c.setAttribute("aria-selected", "false");
    });
    chip.classList.add("active");
    chip.setAttribute("aria-selected", "true");

    applyDealsFilter(chip.dataset.filter);
  });
});

// init + handle resize
window.addEventListener("load", () => layoutCarousel(true));
window.addEventListener("resize", () => layoutCarousel(true));

const whySection = document.querySelector(".why2");

if (whySection) {
  // Activate reveal mode (CSS will hide items until is-visible)
  whySection.dataset.animate = "true";

  // If already in view on load, show instantly
  const showNow = () => {
    const r = whySection.getBoundingClientRect();
    if (r.top < window.innerHeight * 0.85) {
      whySection.classList.add("is-visible");
      return true;
    }
    return false;
  };

  if (!showNow()) {
    const obs = new IntersectionObserver((entries) => {
      entries.forEach((e) => {
        if (e.isIntersecting) {
          whySection.classList.add("is-visible");
          obs.disconnect();
        }
      });
    }, { threshold: 0.2 });

    obs.observe(whySection);
  }

  window.addEventListener("load", showNow);
}