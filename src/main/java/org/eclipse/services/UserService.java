package org.eclipse.services;

import java.util.List;
import java.util.Optional;

import org.eclipse.dao.UserDAO;
import org.eclipse.enums.Role;
import org.eclipse.model.User;

/**
 * UserService - Service layer for User entity
 * Provides business logic for user management operations (CRUD)
 * For authentication operations, use AuthService instead
 */
public class UserService {

	private UserDAO userDAO;

	// Constructor
	public UserService() {
		this.userDAO = new UserDAO();
	}

	// Constructor with custom DAO (for testing or custom persistence unit)
	public UserService(UserDAO userDAO) {
		this.userDAO = userDAO;
	}

	// ========== CREATE OPERATIONS ==========

	/**
	 * Create a new user (admin operation)
	 * For user registration, use AuthService.registerUser() instead
	 */
	public User createUser(User user) {
		validateUser(user);
		return userDAO.save(user);
	}

	// ========== READ OPERATIONS ==========

	/**
	 * Find user by ID
	 */
	public Optional<User> getUserById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return userDAO.findById(id);
	}

	/**
	 * Find user by email
	 */
	public Optional<User> getUserByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		return userDAO.findByEmail(email);
	}

	/**
	 * Get all users
	 */
	public List<User> getAllUsers() {
		return userDAO.findAll();
	}

	/**
	 * Get users by role
	 */
	public List<User> getUsersByRole(Role role) {
		if (role == null) {
			throw new IllegalArgumentException("Role cannot be null");
		}
		return userDAO.findByRole(role);
	}

	/**
	 * Search users by name
	 */
	public List<User> searchUsersByName(String name) {
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Search name cannot be null or empty");
		}
		return userDAO.searchByName(name);
	}

	/**
	 * Check if email exists
	 */
	public boolean isEmailExists(String email) {
		if (email == null || email.trim().isEmpty()) {
			return false;
		}
		return userDAO.emailExists(email);
	}

	/**
	 * Get total user count
	 */
	public long getTotalUserCount() {
		return userDAO.count();
	}

	/**
	 * Get user count by role
	 */
	public long getUserCountByRole(Role role) {
		if (role == null) {
			throw new IllegalArgumentException("Role cannot be null");
		}
		return userDAO.countByRole(role);
	}

	/**
	 * Get paginated users
	 */
	public List<User> getUsersPaginated(int pageNumber, int pageSize) {
		if (pageNumber <= 0) {
			throw new IllegalArgumentException("Page number must be greater than 0");
		}
		if (pageSize <= 0) {
			throw new IllegalArgumentException("Page size must be greater than 0");
		}
		return userDAO.findPaginated(pageNumber, pageSize);
	}

	// ========== UPDATE OPERATIONS ==========

	/**
	 * Update user information (profile data only, not password)
	 * For password changes, use AuthService.changePassword() instead
	 */
	public User updateUser(User user) {
		if (user == null || user.getId() == null) {
			throw new IllegalArgumentException("User and user ID cannot be null");
		}

		// Check if user exists
		Optional<User> existingUser = userDAO.findById(user.getId());
		if (!existingUser.isPresent()) {
			throw new IllegalArgumentException("User not found with ID: " + user.getId());
		}

		// Validate user data
		validateUser(user);

		return userDAO.update(user);
	}

	// ========== DELETE OPERATIONS ==========

	/**
	 * Delete user by ID
	 */
	public boolean deleteUser(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return userDAO.delete(id);
	}

	/**
	 * Delete user by email
	 */
	public boolean deleteUserByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		return userDAO.deleteByEmail(email);
	}

	// ========== VALIDATION ==========

	/**
	 * Validate user data
	 */
	private void validateUser(User user) {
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
		if (user.getRole() == null) {
			throw new IllegalArgumentException("Role cannot be null");
		}
	}

	/**
	 * Validate email format
	 */
	private boolean isValidEmail(String email) {
		String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
		return email != null && email.matches(emailRegex);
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
