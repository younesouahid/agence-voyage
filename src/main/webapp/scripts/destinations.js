// ============================================
// DESTINATIONS - MODAL OPEN/CLOSE + EDIT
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
  const destId = document.getElementById('destId');
  const formMethod = document.getElementById('formMethod');
  const destCountry = document.getElementById('destCountry');
  const destCity = document.getElementById('destCity');
  const destDescription = document.getElementById('destDescription');

  // ============================================
  // OPEN MODAL FOR ADD MODE
  // ============================================
  function openModal() {
    // Reset form for add mode
    if (manageForm) {
      manageForm.reset();
    }
    if (destId) destId.value = '';
    if (formMethod) formMethod.value = 'POST';
    if (modeLabel) modeLabel.textContent = 'Add';
    if (btnSubmit) btnSubmit.textContent = 'Save';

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
  function openEditModal(destData) {
    // Populate form with destination data
    if (destId) destId.value = destData.id || '';
    if (formMethod) formMethod.value = 'PUT';
    if (destCountry) destCountry.value = destData.country || '';
    if (destCity) destCity.value = destData.city || '';
    if (destDescription) destDescription.value = destData.description || '';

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
      const destData = {
        id: btn.dataset.id,
        country: btn.dataset.country,
        city: btn.dataset.city,
        description: btn.dataset.description
      };
      console.log('Destination data:', destData);
      openEditModal(destData);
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
