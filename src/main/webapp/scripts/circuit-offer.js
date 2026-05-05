// ============================================
// CIRCUIT OFFER - MODAL OPEN/CLOSE + EDIT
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
  const circuitId = document.getElementById('circuitId');
  const formMethod = document.getElementById('formMethod');
  const circuitName = document.getElementById('circuitName');
  const circuitDescription = document.getElementById('circuitDescription');
  const circuitDuration = document.getElementById('circuitDuration');
  const circuitPrice = document.getElementById('circuitPrice');
  const circuitStartDate = document.getElementById('circuitStartDate');
  const circuitCountry = document.getElementById('circuitCountry');
  const circuitImageFile = document.getElementById('circuitImageFile');
  const circuitImageUrl = document.getElementById('circuitImageUrl');

  // ============================================
  // OPEN MODAL FOR ADD MODE
  // ============================================
  function openModal() {
    // Reset form for add mode
    if (manageForm) {
      manageForm.reset();
    }
    if (circuitId) circuitId.value = '';
    if (formMethod) formMethod.value = 'POST';
    if (modeLabel) modeLabel.textContent = 'Add';
    if (btnSubmit) btnSubmit.textContent = 'Save';
    if (circuitImageUrl) circuitImageUrl.value = '';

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
  function openEditModal(circuitData) {
    // Populate form with circuit data
    if (circuitId) circuitId.value = circuitData.id || '';
    if (formMethod) formMethod.value = 'PUT';
    if (circuitName) circuitName.value = circuitData.name || '';
    if (circuitDescription) circuitDescription.value = circuitData.description || '';
    if (circuitDuration) circuitDuration.value = circuitData.duration || '';
    if (circuitPrice) circuitPrice.value = circuitData.price || '';
    if (circuitStartDate) circuitStartDate.value = circuitData.startdate || '';
    if (circuitCountry) circuitCountry.value = circuitData.country || '';
    if (circuitImageUrl) circuitImageUrl.value = circuitData.imageurl || '';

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
      const circuitData = {
        id: btn.dataset.id,
        name: btn.dataset.name,
        description: btn.dataset.description,
        duration: btn.dataset.duration,
        price: btn.dataset.price,
        startdate: btn.dataset.startdate,
        country: btn.dataset.country,
        imageurl: btn.dataset.imageurl
      };
      console.log('Circuit data:', circuitData);
      openEditModal(circuitData);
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