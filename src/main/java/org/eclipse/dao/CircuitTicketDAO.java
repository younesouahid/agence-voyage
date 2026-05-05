package org.eclipse.dao;

import java.util.List;
import java.util.Optional;

import org.eclipse.model.CircuitTicket;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class CircuitTicketDAO {

	private EntityManagerFactory emf;

	// Constructor
	public CircuitTicketDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	// Constructor with custom persistence unit
	public CircuitTicketDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// ========== CREATE ==========

	/**
	 * Save a new circuit ticket to the database
	 */
	public CircuitTicket save(CircuitTicket ticket) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			em.persist(ticket);

			transaction.commit();
			return ticket;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving circuit ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== READ ==========

	/**
	 * Find circuit ticket by ID
	 */
	public Optional<CircuitTicket> findById(Long id) {
		EntityManager em = emf.createEntityManager();

		try {
			CircuitTicket ticket = em.find(CircuitTicket.class, id);
			return Optional.ofNullable(ticket);

		} finally {
			em.close();
		}
	}

	/**
	 * Find circuit ticket by email
	 */
	public Optional<CircuitTicket> findByEmail(String email) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<CircuitTicket> query = em.createQuery(
					"SELECT ct FROM CircuitTicket ct WHERE ct.email = :email", CircuitTicket.class);
			query.setParameter("email", email);

			CircuitTicket ticket = query.getSingleResult();
			return Optional.of(ticket);

		} catch (NoResultException e) {
			return Optional.empty();

		} finally {
			em.close();
		}
	}

	/**
	 * Find all circuit tickets
	 */
	public List<CircuitTicket> findAll() {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<CircuitTicket> query = em.createQuery(
					"SELECT ct FROM CircuitTicket ct ORDER BY ct.createdAt DESC", CircuitTicket.class);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find circuit tickets by reservation ID
	 */
	public List<CircuitTicket> findByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<CircuitTicket> query = em.createQuery(
					"SELECT ct FROM CircuitTicket ct WHERE ct.circuitReservation.id = :reservationId ORDER BY ct.createdAt DESC", 
					CircuitTicket.class);
			query.setParameter("reservationId", reservationId);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find circuit tickets by email
	 */
	public List<CircuitTicket> findAllByEmail(String email) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<CircuitTicket> query = em.createQuery(
					"SELECT ct FROM CircuitTicket ct WHERE ct.email = :email ORDER BY ct.createdAt DESC", 
					CircuitTicket.class);
			query.setParameter("email", email);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Search circuit tickets by name (first name or last name)
	 */
	public List<CircuitTicket> searchByName(String name) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<CircuitTicket> query = em.createQuery(
					"SELECT ct FROM CircuitTicket ct WHERE LOWER(ct.firstName) LIKE LOWER(:name) OR LOWER(ct.lastName) LIKE LOWER(:name)", 
					CircuitTicket.class);
			query.setParameter("name", "%" + name + "%");
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Search circuit tickets by phone number
	 */
	public List<CircuitTicket> searchByPhoneNumber(String phoneNumber) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<CircuitTicket> query = em.createQuery(
					"SELECT ct FROM CircuitTicket ct WHERE ct.phoneNumber LIKE :phone", 
					CircuitTicket.class);
			query.setParameter("phone", "%" + phoneNumber + "%");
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
					"SELECT COUNT(ct) FROM CircuitTicket ct WHERE ct.email = :email", Long.class)
					.setParameter("email", email)
					.getSingleResult();

			return count > 0;

		} finally {
			em.close();
		}
	}

	/**
	 * Count all circuit tickets
	 */
	public long count() {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery("SELECT COUNT(ct) FROM CircuitTicket ct", Long.class)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	/**
	 * Count circuit tickets by reservation ID
	 */
	public long countByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery(
					"SELECT COUNT(ct) FROM CircuitTicket ct WHERE ct.circuitReservation.id = :reservationId", Long.class)
					.setParameter("reservationId", reservationId)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	// ========== UPDATE ==========

	/**
	 * Update existing circuit ticket
	 */
	public CircuitTicket update(CircuitTicket ticket) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			CircuitTicket updatedTicket = em.merge(ticket);

			transaction.commit();
			return updatedTicket;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating circuit ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== DELETE ==========

	/**
	 * Delete circuit ticket by ID
	 */
	public boolean deleteById(Long id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			CircuitTicket ticket = em.find(CircuitTicket.class, id);
			if (ticket != null) {
				em.remove(ticket);
				transaction.commit();
				return true;
			}

			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting circuit ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete circuit ticket entity
	 */
	public void delete(CircuitTicket ticket) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			if (!em.contains(ticket)) {
				ticket = em.merge(ticket);
			}
			em.remove(ticket);

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting circuit ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete all circuit tickets by reservation ID
	 */
	public int deleteByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery(
					"DELETE FROM CircuitTicket ct WHERE ct.circuitReservation.id = :reservationId")
					.setParameter("reservationId", reservationId)
					.executeUpdate();

			transaction.commit();
			return deletedCount;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting circuit tickets by reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete all circuit tickets
	 */
	public int deleteAll() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery("DELETE FROM CircuitTicket ct").executeUpdate();

			transaction.commit();
			return deletedCount;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting all circuit tickets: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== UTILITY ==========

	/**
	 * Close the EntityManagerFactory
	 */
	public void close() {
		if (emf != null && emf.isOpen()) {
			emf.close();
		}
	}
}
