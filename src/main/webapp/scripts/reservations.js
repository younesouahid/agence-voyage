const tabBtns = document.querySelectorAll(".tabs .tab");
const tbody = document.getElementById("tbody");
const rows = Array.from(tbody.querySelectorAll("tr"));

const qInput = document.getElementById("q");
const tableTitle = document.getElementById("tableTitle");
const tableSub = document.getElementById("tableSub");
const countPill = document.getElementById("countPill");
const emptyState = document.getElementById("emptyState");

const modal = document.getElementById("modal");

// ===== State (UI only)
let activeTab = "flights";

// ===== Helpers
function labelForTab(tab){
  if (tab === "flights") return { title: "Flights Bookings", sub: "Manage your flight reservations." };
  if (tab === "hotels") return { title: "Hotels Bookings", sub: "Manage your hotel reservations." };
  return { title: "Tourist Circuit Bookings", sub: "Manage your tourist circuits reservations." };
}

function normalize(s){
  return (s || "").toLowerCase().trim();
}

function applyFilter(){
  const q = normalize(qInput.value);

  let visible = 0;

  rows.forEach(tr => {
    const matchesTab = tr.dataset.type === activeTab;

    // Search across the whole row text (UI only)
    const hay = normalize(tr.textContent);
    const matchesSearch = q === "" ? true : hay.includes(q);

    const show = matchesTab && matchesSearch;
    tr.style.display = show ? "" : "none";

    if (show) visible++;
  });

  // Title + count
  const t = labelForTab(activeTab);
  tableTitle.textContent = t.title;
  tableSub.textContent = t.sub;
  countPill.textContent = `Showing: ${visible} booking${visible === 1 ? "" : "s"}`;

  // Empty state
  emptyState.hidden = visible !== 0;
}

// ===== Tabs
tabBtns.forEach(btn => {
  btn.addEventListener("click", () => {
    activeTab = btn.dataset.tab;

    tabBtns.forEach(b => {
      const on = b.dataset.tab === activeTab;
      b.classList.toggle("is-active", on);
      b.setAttribute("aria-selected", on ? "true" : "false");
    });

    applyFilter();
  });
});

// ===== Search
qInput.addEventListener("input", applyFilter);

// ===== Cancel modal (UI only)
function openModal(){
  modal.classList.add("is-open");
  modal.setAttribute("aria-hidden", "false");
}
function closeModal(){
  modal.classList.remove("is-open");
  modal.setAttribute("aria-hidden", "true");
}

tbody.addEventListener("click", (e) => {
  const cancelBtn = e.target.closest("[data-cancel]");
  if (!cancelBtn) return;

  // UI only: show modal
  openModal();
});

modal.addEventListener("click", (e) => {
  if (e.target.closest("[data-close]")) closeModal();
});

// ESC to close
document.addEventListener("keydown", (e) => {
  if (e.key === "Escape") closeModal();
});

// ===== Buttons (UI only)
document.getElementById("refreshBtn")?.addEventListener("click", () => {
  qInput.value = "";
  applyFilter();
});
document.getElementById("exportBtn")?.addEventListener("click", () => {
  // UI only
  openModal();
});

// ===== Init
applyFilter();