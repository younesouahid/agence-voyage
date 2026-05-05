const payTabs = document.querySelectorAll(".pay-tab");
const payPanels = document.querySelectorAll(".pay-panel");

payTabs.forEach(btn => {
  btn.addEventListener("click", () => {
    const mode = btn.dataset.pay;

    payTabs.forEach(t => {
      t.classList.remove("is-active");
      t.setAttribute("aria-selected", "false");
    });
    btn.classList.add("is-active");
    btn.setAttribute("aria-selected", "true");

    payPanels.forEach(p => {
      p.classList.toggle("is-hidden", p.dataset.panel !== mode);
    });
  });
});