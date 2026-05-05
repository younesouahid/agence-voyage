// ============================================
// HOTELS - MODAL OPEN/CLOSE + EDIT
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
  const hotelId = document.getElementById('hotelId');
  const formMethod = document.getElementById('formMethod');
  const hotelName = document.getElementById('hotelName');
  const hotelDestination = document.getElementById('hotelDestination');
  const hotelPrice = document.getElementById('hotelPrice');
  const hotelRooms = document.getElementById('hotelRooms');
  const hotelDescription = document.getElementById('hotelDescription');
  const hotelImageFile = document.getElementById('hotelImageFile');
  const hotelImageUrl = document.getElementById('hotelImageUrl');

  // ============================================
  // OPEN MODAL FOR ADD MODE
  // ============================================
  function openModal() {
    // Reset form for add mode
    if (manageForm) {
      manageForm.reset();
    }
    if (hotelId) hotelId.value = '';
    if (formMethod) formMethod.value = 'POST';
    if (modeLabel) modeLabel.textContent = 'Add';
    if (btnSubmit) btnSubmit.textContent = 'Save';
    if (hotelImageUrl) hotelImageUrl.value = '';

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
  function openEditModal(hotelData) {
    // Populate form with hotel data
    if (hotelId) hotelId.value = hotelData.id || '';
    if (formMethod) formMethod.value = 'PUT';
    if (hotelName) hotelName.value = hotelData.name || '';
    if (hotelDestination) hotelDestination.value = hotelData.destinationid || '';
    if (hotelPrice) hotelPrice.value = hotelData.price || '';
    if (hotelRooms) hotelRooms.value = hotelData.rooms || '';
    if (hotelDescription) hotelDescription.value = hotelData.description || '';
    if (hotelImageUrl) hotelImageUrl.value = hotelData.imageurl || '';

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
      const hotelData = {
        id: btn.dataset.id,
        name: btn.dataset.name,
        destinationid: btn.dataset.destinationid,
        price: btn.dataset.price,
        rooms: btn.dataset.rooms,
        description: btn.dataset.description,
        imageurl: btn.dataset.imageurl
      };
      console.log('Hotel data:', hotelData);
      openEditModal(hotelData);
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
