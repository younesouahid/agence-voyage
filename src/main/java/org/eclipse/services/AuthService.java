package org.eclipse.services;

import java.util.Optional;

import org.eclipse.dao.UserDAO;
import org.eclipse.enums.Role;
import org.eclipse.model.User;

/**
 * AuthService - Service layer for Authentication and Authorization
 * Handles user registration, login, and authentication operations
 */
public class AuthService {

	private UserDAO userDAO;

	// Constructor
	public AuthService() {
		this.userDAO = new UserDAO();
	}

	// Constructor with custom DAO (for testing or custom persistence unit)
	public AuthService(UserDAO userDAO) {
		this.userDAO = userDAO;
	}

	// ========== REGISTRATION ==========

	/**
	 * Register a new user
	 * Validates that email doesn't already exist before creating
	 * Sets default role as CLIENT if not specified
	 */
	public User registerUser(User user) {
		// Check if email already exists
		if (userDAO.emailExists(user.getEmail())) {
			throw new IllegalArgumentException("Email already exists: " + user.getEmail());
		}

		// Validate user data
		validateUserRegistration(user);

		// Set default role to CLIENT if not specified
		if (user.getRole() == null) {
			user.setRole(Role.CLIENT);
		}

		// Save the user
		return userDAO.save(user);
	}

	/**
	 * Register a new user with specific role (admin operation)
	 */
	public User registerUserWithRole(User user, Role role) {
		// Check if email already exists
		if (userDAO.emailExists(user.getEmail())) {
			throw new IllegalArgumentException("Email already exists: " + user.getEmail());
		}

		// Validate user data
		validateUserRegistration(user);

		// Set the specified role
		user.setRole(role);

		// Save the user
		return userDAO.save(user);
	}

	// ========== AUTHENTICATION ==========

	/**
	 * Authenticate user with email and password
	 * Returns Optional<User> for flexible handling
	 */
	public Optional<User> authenticateUser(String email, String password) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		if (password == null || password.trim().isEmpty()) {
			throw new IllegalArgumentException("Password cannot be null or empty");
		}

		return userDAO.authenticate(email, password);
	}

	/**
	 * Login user and return user if credentials are valid
	 * Throws exception if authentication fails
	 */
	public User login(String email, String password) {
		Optional<User> userOpt = authenticateUser(email, password);
		if (!userOpt.isPresent()) {
			throw new IllegalArgumentException("Invalid email or password");
		}
		return userOpt.get();
	}

	/**
	 * Logout user (placeholder for session management)
	 * In a real application, this would invalidate the user's session/token
	 */
	public void logout(Long userId) {
		// TODO: Implement session invalidation
		// This is a placeholder for future session management implementation
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		// Session/token invalidation logic would go here
	}

	// ========== PASSWORD MANAGEMENT ==========

	/**
	 * Change user password (requires current password verification)
	 */
	public void changePassword(Long userId, String currentPassword, String newPassword) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		if (currentPassword == null || currentPassword.trim().isEmpty()) {
			throw new IllegalArgumentException("Current password cannot be null or empty");
		}
		if (newPassword == null || newPassword.length() < 8) {
			throw new IllegalArgumentException("New password must be at least 8 characters long");
		}
		if (currentPassword.equals(newPassword)) {
			throw new IllegalArgumentException("New password must be different from current password");
		}

		// Verify current password
		Optional<User> userOpt = userDAO.findById(userId);
		if (!userOpt.isPresent()) {
			throw new IllegalArgumentException("User not found");
		}

		User user = userOpt.get();
		if (!user.getPassword().equals(currentPassword)) {
			throw new IllegalArgumentException("Current password is incorrect");
		}

		// Update password
		userDAO.updatePassword(userId, newPassword);
	}

	/**
	 * Reset user password (admin operation - no current password check)
	 * Use for "forgot password" or admin password reset
	 */
	public void resetPassword(Long userId, String newPassword) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		if (newPassword == null || newPassword.length() < 8) {
			throw new IllegalArgumentException("New password must be at least 8 characters long");
		}

		// Verify user exists
		Optional<User> userOpt = userDAO.findById(userId);
		if (!userOpt.isPresent()) {
			throw new IllegalArgumentException("User not found");
		}

		userDAO.updatePassword(userId, newPassword);
	}

	/**
	 * Reset password by email (for "forgot password" flow)
	 */
	public void resetPasswordByEmail(String email, String newPassword) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		if (newPassword == null || newPassword.length() < 8) {
			throw new IllegalArgumentException("New password must be at least 8 characters long");
		}

		// Find user by email
		Optional<User> userOpt = userDAO.findByEmail(email);
		if (!userOpt.isPresent()) {
			throw new IllegalArgumentException("User not found with email: " + email);
		}

		User user = userOpt.get();
		userDAO.updatePassword(user.getId(), newPassword);
	}

	// ========== AUTHORIZATION ==========

	/**
	 * Check if user has admin role
	 */
	public boolean isAdmin(Long userId) {
		if (userId == null || userId <= 0) {
			return false;
		}

		Optional<User> userOpt = userDAO.findById(userId);
		return userOpt.isPresent() && userOpt.get().getRole() == Role.ADMIN;
	}

	/**
	 * Check if user has client role
	 */
	public boolean isClient(Long userId) {
		if (userId == null || userId <= 0) {
			return false;
		}

		Optional<User> userOpt = userDAO.findById(userId);
		return userOpt.isPresent() && userOpt.get().getRole() == Role.CLIENT;
	}

	/**
	 * Check if user has specific role
	 */
	public boolean hasRole(Long userId, Role role) {
		if (userId == null || userId <= 0 || role == null) {
			return false;
		}

		Optional<User> userOpt = userDAO.findById(userId);
		return userOpt.isPresent() && userOpt.get().getRole() == role;
	}

	// ========== VALIDATION ==========

	/**
	 * Validate user registration data
	 */
	private void validateUserRegistration(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		if (user.getFirstName() == null || user.getFirstName().trim().isEmpty()) {
			throw new IllegalArgumentException("First name cannot be null or empty");
		}
		if (user.getLastName() == null || user.getLastName().trim().isEmpty()) {
			throw new IllegalArgumentException("Last name cannot be null or empty");
		}
		if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		if (!isValidEmail(user.getEmail())) {
			throw new IllegalArgumentException("Invalid email format");
		}
		if (user.getPassword() == null || user.getPassword().length() < 8) {
			throw new IllegalArgumentException("Password must be at least 8 characters long");
		}
	}

	/**
	 * Validate email format
	 */
	private boolean isValidEmail(String email) {
		String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
		return email != null && email.matches(emailRegex);
	}

	/**
	 * Check if email is available for registration
	 */
	public boolean isEmailAvailable(String email) {
		if (email == null || email.trim().isEmpty()) {
			return false;
		}
		return !userDAO.emailExists(email);
	}

	// ========== RESOURCE MANAGEMENT ==========

	/**
	 * Close service and release resources
	 */
	public void close() {
		if (userDAO != null) {
			userDAO.close();
		}
	}
}
