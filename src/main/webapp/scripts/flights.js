// ============================================
// FLIGHTS - MODAL OPEN/CLOSE + EDIT
// ============================================

(function() {
  'use strict';

  // DOM Elements
  const modal = document.getElementById('modal');
  const modalOverlay = document.getElementById('modalOverlay');
  const btnAdd = document.getElementById('btnAdd');
  const btnClose = document.getElementById('btnClose');
  const btnCancel = document.getElementById('btnCancel');
  const manageForm = document.getElementById('manageForm');
  const modeLabel = document.getElementById('modeLabel');
  const btnSubmit = document.getElementById('btnSubmit');

  // Form fields
  const flightId = document.getElementById('flightId');
  const formMethod = document.getElementById('formMethod');
  const flightDeparture = document.getElementById('flightDeparture');
  const flightArrival = document.getElementById('flightArrival');
  const flightDepartureDate = document.getElementById('flightDepartureDate');
  const flightReturnDate = document.getElementById('flightReturnDate');
  const flightPrice = document.getElementById('flightPrice');
  const flightSeats = document.getElementById('flightSeats');
  const flightImageFile = document.getElementById('flightImageFile');
  const flightImageUrl = document.getElementById('flightImageUrl');

  // ============================================
  // OPEN MODAL FOR ADD MODE
  // ============================================
  function openModal() {
    // Reset form for add mode
    if (manageForm) {
      manageForm.reset();
    }
    if (flightId) flightId.value = '';
    if (formMethod) formMethod.value = 'POST';
    if (modeLabel) modeLabel.textContent = 'Add';
    if (btnSubmit) btnSubmit.textContent = 'Save';
    if (flightImageUrl) flightImageUrl.value = '';

    if (modal) {
      modal.style.display = 'block';
    }
    if (modalOverlay) {
      modalOverlay.style.display = 'block';
    }
    document.body.style.overflow = 'hidden';
  }

  // ============================================
  // OPEN MODAL FOR EDIT MODE
  // ============================================
  function openEditModal(flightData) {
    // Populate form with flight data
    if (flightId) flightId.value = flightData.id || '';
    if (formMethod) formMethod.value = 'PUT';
    if (flightDeparture) flightDeparture.value = flightData.departureid || '';
    if (flightArrival) flightArrival.value = flightData.arrivalid || '';
    if (flightDepartureDate) flightDepartureDate.value = flightData.departuredate || '';
    if (flightReturnDate) flightReturnDate.value = flightData.returndate || '';
    if (flightPrice) flightPrice.value = flightData.price || '';
    if (flightSeats) flightSeats.value = flightData.seats || '';
    if (flightImageUrl) flightImageUrl.value = flightData.imageurl || '';

    if (modeLabel) modeLabel.textContent = 'Edit';
    if (btnSubmit) btnSubmit.textContent = 'Update';

    if (modal) {
      modal.style.display = 'block';
    }
    if (modalOverlay) {
      modalOverlay.style.display = 'block';
    }
    document.body.style.overflow = 'hidden';
  }

  // ============================================
  // CLOSE MODAL
  // ============================================
  function closeModal() {
    if (modal) {
      modal.style.display = 'none';
    }
    if (modalOverlay) {
      modalOverlay.style.display = 'none';
    }
    document.body.style.overflow = '';
  }

  // ============================================
  // EVENT LISTENERS
  // ============================================

  // Open modal for add
  if (btnAdd) {
    btnAdd.addEventListener('click', openModal);
  }

  // Handle edit buttons
  document.addEventListener('click', function(e) {
    console.log('Click detected on:', e.target);
    if (e.target && e.target.classList.contains('btn-edit')) {
      console.log('Edit button clicked!');
      const btn = e.target;
      const flightData = {
        id: btn.dataset.id,
        departureid: btn.dataset.departureid,
        arrivalid: btn.dataset.arrivalid,
        departuredate: btn.dataset.departuredate,
        returndate: btn.dataset.returndate,
        price: btn.dataset.price,
        seats: btn.dataset.seats,
        imageurl: btn.dataset.imageurl
      };
      console.log('Flight data:', flightData);
      openEditModal(flightData);
    }
  });

  // Close modal
  if (btnClose) {
    btnClose.addEventListener('click', closeModal);
  }

  if (btnCancel) {
    btnCancel.addEventListener('click', closeModal);
  }

  if (modalOverlay) {
    modalOverlay.addEventListener('click', closeModal);
  }

  // Close with ESC key
  document.addEventListener('keydown', function(e) {
    if (e.key === 'Escape') {
      closeModal();
    }
  });

  // ============================================
  // INITIALIZE - HIDE MODAL ON LOAD
  // ============================================
  if (modal) modal.style.display = 'none';
  if (modalOverlay) modalOverlay.style.display = 'none';

})();
