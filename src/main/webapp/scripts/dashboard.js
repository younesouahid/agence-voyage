function getRole(){
  const p = new URLSearchParams(window.location.search);
  const role = (p.get("role") || "admin").toLowerCase();
  return (role === "client") ? "client" : "admin";
}

function applyRoleUI(role){
  const isAdmin = role === "admin";

  // profile label
  document.getElementById("profileRole").textContent = isAdmin ? "Admin" : "Client";
  document.getElementById("profileName").textContent = isAdmin ? "Zakaria" : "My Account";

  // welcome line
  document.getElementById("welcomeLine").textContent = isAdmin
    ? "Hello Zakaria, welcome back!"
    : "Hello, manage your bookings easily.";

  // hide/show admin stuff
  document.querySelectorAll(".is-admin").forEach(el => {
    el.style.display = isAdmin ? "" : "none";
  });

  // show client-only links
  document.querySelectorAll(".is-client").forEach(el => {
    el.style.display = isAdmin ? "none" : "";
  });

  // update stats labels for client
  if (!isAdmin){
    document.getElementById("stat1Label").textContent = "Upcoming Trips";
    document.getElementById("stat1Value").textContent = "2";
    document.getElementById("stat2Label").textContent = "My Bookings";
    document.getElementById("stat2Value").textContent = "7";
  }
}

// Fill bar chart (front-end only)
function renderBars(){
  const chart = document.getElementById("barChart");
  const months = ["Jan","Feb","Mar","Apr","May","Jun","Jul","Aug"];

  // fake values (no backend)
  const revenue = [60, 35, 55, 80, 40, 65, 30, 50];     // 0..100
  const sales   = [25, 18, 22, 34, 20, 28, 16, 24];
  const appt    = [45, 28, 30, 55, 32, 48, 22, 38];

  chart.innerHTML = "";

  months.forEach((m, i) => {
    const wrap = document.createElement("div");
    wrap.className = "bar";

    // background column height container
    const col = document.createElement("div");
    col.className = "bar-col";
    col.style.height = "150px";

    // stack style (3 fills)
    // make three separate inner bars sitting at bottom with different widths (same width, different colors)
    const fillRevenue = document.createElement("div");
    fillRevenue.className = "bar-fill";
    fillRevenue.style.height = revenue[i] + "%";

    const fillAppt = document.createElement("div");
    fillAppt.className = "bar-fill soft";
    fillAppt.style.height = appt[i] + "%";
    fillAppt.style.position = "absolute";
    fillAppt.style.left = "0";
    fillAppt.style.right = "0";
    fillAppt.style.bottom = "0";
    fillAppt.style.opacity = ".55";

    const fillSales = document.createElement("div");
    fillSales.className = "bar-fill dark";
    fillSales.style.height = sales[i] + "%";
    fillSales.style.position = "absolute";
    fillSales.style.left = "0";
    fillSales.style.right = "0";
    fillSales.style.bottom = "0";
    fillSales.style.opacity = ".80";

    // position helpers
    col.style.position = "relative";
    fillRevenue.style.position = "absolute";
    fillRevenue.style.left = "0";
    fillRevenue.style.right = "0";
    fillRevenue.style.bottom = "0";

    col.appendChild(fillAppt);
    col.appendChild(fillSales);
    col.appendChild(fillRevenue);

	const label = document.createElement("div");
	 label.className = "bar-label";
	    label.textContent = m;

	    wrap.appendChild(col);
	    wrap.appendChild(label);
	    chart.appendChild(wrap);
  });
}

// Sidebar active state (front-end only demo)
document.addEventListener("click", (e) => {
  const link = e.target.closest(".sb-link");
  if (!link) return;
  document.querySelectorAll(".sb-link").forEach(a => a.classList.remove("is-active"));
  link.classList.add("is-active");
});

// Init
const role = getRole();
applyRoleUI(role);
renderBars();