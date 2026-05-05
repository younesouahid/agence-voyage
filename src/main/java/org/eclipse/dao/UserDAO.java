package org.eclipse.dao;

import java.util.List;
import java.util.Optional;

import org.eclipse.enums.Role;
import org.eclipse.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class UserDAO {

	private EntityManagerFactory emf;

	// Constructor
	public UserDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	// Constructor with custom persistence unit
	public UserDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// ========== CREATE ==========

	/**
	 * Save a new user to the database
	 */
	public User save(User user) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			em.persist(user);

			transaction.commit();
			return user;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving user: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== READ ==========

	/**
	 * Find user by ID
	 */
	public Optional<User> findById(Long id) {
		EntityManager em = emf.createEntityManager();

		try {
			User user = em.find(User.class, id);
			return Optional.ofNullable(user);

		} finally {
			em.close();
		}
	}

	/**
	 * Find user by email
	 */
	public Optional<User> findByEmail(String email) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<User> query = em.createQuery(
					"SELECT u FROM User u WHERE u.email = :email", User.class);
			query.setParameter("email", email);

			User user = query.getSingleResult();
			return Optional.of(user);

		} catch (NoResultException e) {
			return Optional.empty();

		} finally {
			em.close();
		}
	}

	/**
	 * Find all users
	 */
	public List<User> findAll() {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<User> query = em.createQuery(
					"SELECT u FROM User u ORDER BY u.createdAt DESC", User.class);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find users by role
	 */
	public List<User> findByRole(Role role) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<User> query = em.createQuery(
					"SELECT u FROM User u WHERE u.role = :role ORDER BY u.createdAt DESC", User.class);
			query.setParameter("role", role);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Search users by name (first name or last name)
	 */
	public List<User> searchByName(String name) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<User> query = em.createQuery(
					"SELECT u FROM User u WHERE LOWER(u.firstName) LIKE LOWER(:name) OR LOWER(u.lastName) LIKE LOWER(:name)", 
					User.class);
			query.setParameter("name", "%" + name + "%");
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Check if email exists
	 */
	public boolean emailExists(String email) {
		EntityManager em = emf.createEntityManager();

		try {
			Long count = em.createQuery(
					"SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class)
					.setParameter("email", email)
					.getSingleResult();

			return count > 0;

		} finally {
			em.close();
		}
	}

	/**
	 * Count all users
	 */
	public long count() {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery("SELECT COUNT(u) FROM User u", Long.class)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	/**
	 * Count users by role
	 */
	public long countByRole(Role role) {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery(
					"SELECT COUNT(u) FROM User u WHERE u.role = :role", Long.class)
					.setParameter("role", role)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	// ========== UPDATE ==========

	/**
	 * Update an existing user
	 */
	public User update(User user) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			User updatedUser = em.merge(user);

			transaction.commit();
			return updatedUser;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating user: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Update user password
	 */
	public void updatePassword(Long userId, String newPassword) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			User user = em.find(User.class, userId);
			if (user != null) {
				user.setPassword(newPassword);
				em.merge(user);
			}

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating password: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== DELETE ==========

	/**
	 * Delete user by ID
	 */
	public boolean delete(Long id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			User user = em.find(User.class, id);
			if (user != null) {
				em.remove(user);
				transaction.commit();
				return true;
			}

			transaction.commit();
			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting user: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete user by email
	 */
	public boolean deleteByEmail(String email) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery(
					"DELETE FROM User u WHERE u.email = :email")
					.setParameter("email", email)
					.executeUpdate();

			transaction.commit();
			return deletedCount > 0;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting user by email: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete all users (use with caution!)
	 */
	public int deleteAll() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery("DELETE FROM User").executeUpdate();

			transaction.commit();
			return deletedCount;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting all users: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== UTILITY METHODS ==========

	/**
	 * Authenticate user (simple email/password check)
	 */
	public Optional<User> authenticate(String email, String password) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<User> query = em.createQuery(
					"SELECT u FROM User u WHERE u.email = :email AND u.password = :password", 
					User.class);
			query.setParameter("email", email);
			query.setParameter("password", password);

			User user = query.getSingleResult();
			return Optional.of(user);

		} catch (NoResultException e) {
			return Optional.empty();

		} finally {
			em.close();
		}
	}

	/**
	 * Get paginated users
	 */
	public List<User> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<User> query = em.createQuery(
					"SELECT u FROM User u ORDER BY u.createdAt DESC", User.class);
			query.setFirstResult((pageNumber - 1) * pageSize);
			query.setMaxResults(pageSize);

			return query.getResultList();

		} finally {
			em.close();
		}
	}

	// ========== RESOURCE MANAGEMENT ==========

	/**
	 * Close EntityManagerFactory (call when application shuts down)
	 */
	public void close() {
		if (emf != null && emf.isOpen()) {
			emf.close();
		}
	}
}