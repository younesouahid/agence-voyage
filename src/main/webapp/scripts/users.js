// ============================================
// USERS - MODAL OPEN/CLOSE + EDIT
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
  const userId = document.getElementById('userId');
  const formMethod = document.getElementById('formMethod');
  const userFirstName = document.getElementById('userFirstName');
  const userLastName = document.getElementById('userLastName');
  const userEmail = document.getElementById('userEmail');
  const userPassword = document.getElementById('userPassword');
  const userPhone = document.getElementById('userPhone');
  const userRole = document.getElementById('userRole');

  // ============================================
  // OPEN MODAL FOR ADD MODE
  // ============================================
  function openModal() {
    // Reset form for add mode
    if (manageForm) {
      manageForm.reset();
    }
    if (userId) userId.value = '';
    if (formMethod) formMethod.value = 'POST';
    if (modeLabel) modeLabel.textContent = 'Add';
    if (btnSubmit) btnSubmit.textContent = 'Save';

    // Make password field required for add mode
    if (userPassword) {
      userPassword.required = true;
      userPassword.placeholder = '••••••••';
    }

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
  function openEditModal(userData) {
    // Populate form with user data
    if (userId) userId.value = userData.id || '';
    if (formMethod) formMethod.value = 'PUT';
    if (userFirstName) userFirstName.value = userData.firstname || '';
    if (userLastName) userLastName.value = userData.lastname || '';
    if (userEmail) userEmail.value = userData.email || '';
    if (userPhone) userPhone.value = userData.phone || '';
    if (userRole) userRole.value = userData.role || 'CLIENT';

    // Clear password and make it optional for edit mode
    if (userPassword) {
      userPassword.value = '';
      userPassword.required = false;
      userPassword.placeholder = 'Leave blank to keep current password';
    }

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
      const userData = {
        id: btn.dataset.id,
        firstname: btn.dataset.firstname,
        lastname: btn.dataset.lastname,
        email: btn.dataset.email,
        phone: btn.dataset.phone,
        role: btn.dataset.role
      };
      console.log('User data:', userData);
      openEditModal(userData);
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
