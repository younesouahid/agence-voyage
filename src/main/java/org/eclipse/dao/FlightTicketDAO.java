package org.eclipse.dao;

import java.util.List;
import java.util.Optional;

import org.eclipse.model.FlightTicket;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class FlightTicketDAO {

	private EntityManagerFactory emf;

	// Constructor
	public FlightTicketDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	// Constructor with custom persistence unit
	public FlightTicketDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// ========== CREATE ==========

	/**
	 * Save a new flight ticket to the database
	 */
	public FlightTicket save(FlightTicket ticket) {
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
			throw new RuntimeException("Error saving flight ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== READ ==========

	/**
	 * Find flight ticket by ID
	 */
	public Optional<FlightTicket> findById(Long id) {
		EntityManager em = emf.createEntityManager();

		try {
			FlightTicket ticket = em.find(FlightTicket.class, id);
			return Optional.ofNullable(ticket);

		} finally {
			em.close();
		}
	}

	/**
	 * Find flight ticket by email
	 */
	public Optional<FlightTicket> findByEmail(String email) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<FlightTicket> query = em.createQuery(
					"SELECT ft FROM FlightTicket ft WHERE ft.email = :email", FlightTicket.class);
			query.setParameter("email", email);

			FlightTicket ticket = query.getSingleResult();
			return Optional.of(ticket);

		} catch (NoResultException e) {
			return Optional.empty();

		} finally {
			em.close();
		}
	}

	/**
	 * Find all flight tickets
	 */
	public List<FlightTicket> findAll() {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<FlightTicket> query = em.createQuery(
					"SELECT ft FROM FlightTicket ft ORDER BY ft.createdAt DESC", FlightTicket.class);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find flight tickets by reservation ID
	 */
	public List<FlightTicket> findByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<FlightTicket> query = em.createQuery(
					"SELECT ft FROM FlightTicket ft WHERE ft.flightReservation.id = :reservationId ORDER BY ft.createdAt DESC", 
					FlightTicket.class);
			query.setParameter("reservationId", reservationId);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find flight tickets by email
	 */
	public List<FlightTicket> findAllByEmail(String email) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<FlightTicket> query = em.createQuery(
					"SELECT ft FROM FlightTicket ft WHERE ft.email = :email ORDER BY ft.createdAt DESC", 
					FlightTicket.class);
			query.setParameter("email", email);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Search flight tickets by name (first name or last name)
	 */
	public List<FlightTicket> searchByName(String name) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<FlightTicket> query = em.createQuery(
					"SELECT ft FROM FlightTicket ft WHERE LOWER(ft.firstName) LIKE LOWER(:name) OR LOWER(ft.lastName) LIKE LOWER(:name)", 
					FlightTicket.class);
			query.setParameter("name", "%" + name + "%");
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Search flight tickets by phone number
	 */
	public List<FlightTicket> searchByPhoneNumber(String phoneNumber) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<FlightTicket> query = em.createQuery(
					"SELECT ft FROM FlightTicket ft WHERE ft.phoneNumber LIKE :phone", 
					FlightTicket.class);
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
					"SELECT COUNT(ft) FROM FlightTicket ft WHERE ft.email = :email", Long.class)
					.setParameter("email", email)
					.getSingleResult();

			return count > 0;

		} finally {
			em.close();
		}
	}

	/**
	 * Count all flight tickets
	 */
	public long count() {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery("SELECT COUNT(ft) FROM FlightTicket ft", Long.class)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	/**
	 * Count flight tickets by reservation ID
	 */
	public long countByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery(
					"SELECT COUNT(ft) FROM FlightTicket ft WHERE ft.flightReservation.id = :reservationId", Long.class)
					.setParameter("reservationId", reservationId)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	// ========== UPDATE ==========

	/**
	 * Update existing flight ticket
	 */
	public FlightTicket update(FlightTicket ticket) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			FlightTicket updatedTicket = em.merge(ticket);

			transaction.commit();
			return updatedTicket;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating flight ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== DELETE ==========

	/**
	 * Delete flight ticket by ID
	 */
	public boolean deleteById(Long id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			FlightTicket ticket = em.find(FlightTicket.class, id);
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
			throw new RuntimeException("Error deleting flight ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete flight ticket entity
	 */
	public void delete(FlightTicket ticket) {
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
			throw new RuntimeException("Error deleting flight ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete all flight tickets by reservation ID
	 */
	public int deleteByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery(
					"DELETE FROM FlightTicket ft WHERE ft.flightReservation.id = :reservationId")
					.setParameter("reservationId", reservationId)
					.executeUpdate();

			transaction.commit();
			return deletedCount;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting flight tickets by reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete all flight tickets
	 */
	public int deleteAll() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery("DELETE FROM FlightTicket ft").executeUpdate();

			transaction.commit();
			return deletedCount;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting all flight tickets: " + e.getMessage(), e);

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
