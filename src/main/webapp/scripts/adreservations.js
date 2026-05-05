// ===== BOOKINGS PAGE (JSP-based) =====
(function(){
  const page = document.body?.dataset?.page || "";
  if(page !== "bookings") return;

  const $ = (s, r=document) => r.querySelector(s);
  const $$ = (s, r=document) => Array.from(r.querySelectorAll(s));

  let activeTab = "flights";

  // Get all table sections
  const tables = {
    flights: $("#flights-table"),
    hotels: $("#hotels-table"),
    circuits: $("#circuits-table")
  };

  function setTab(tab){
    activeTab = tab;
    
    // Update tab buttons
    $$(".tab-btn").forEach(b => b.classList.toggle("is-active", b.dataset.tab === tab));
    
    // Show/hide appropriate table
    Object.keys(tables).forEach(key => {
      if(tables[key]){
        tables[key].style.display = (key === tab) ? "block" : "none";
      }
    });
    
    // Clear search when switching tabs
    const searchInput = $("#tableSearch");
    if(searchInput){
      searchInput.value = "";
      filterCurrentTable("");
    }
  }

  function filterCurrentTable(query){
    const currentTable = tables[activeTab];
    if(!currentTable) return;
    
    const rows = $$(".booking-row", currentTable);
    const q = query.toLowerCase().trim();
    
    rows.forEach(row => {
      if(!q){
        row.style.display = "";
        return;
      }
      
      const searchData = (row.dataset.search || "").toLowerCase();
      row.style.display = searchData.includes(q) ? "" : "none";
    });
  }

  // Tab clicks
  document.addEventListener("click", (e)=>{
    const t = e.target.closest(".tab-btn");
    if(t){
      setTab(t.dataset.tab);
      return;
    }
  });

  // Search functionality
  const searchInput = $("#tableSearch");
  if(searchInput){
    searchInput.addEventListener("input", (e) => {
      filterCurrentTable(e.target.value);
    });
  }

  // Initialize - show flights tab by default
  setTab("flights");
})();