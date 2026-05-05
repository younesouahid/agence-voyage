package org.eclipse.dao;

import java.util.List;
import java.util.Optional;

import org.eclipse.model.HotelTicket;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class HotelTicketDAO {

	private EntityManagerFactory emf;

	// Constructor
	public HotelTicketDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	// Constructor with custom persistence unit
	public HotelTicketDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// ========== CREATE ==========

	/**
	 * Save a new hotel ticket to the database
	 */
	public HotelTicket save(HotelTicket ticket) {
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
			throw new RuntimeException("Error saving hotel ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== READ ==========

	/**
	 * Find hotel ticket by ID
	 */
	public Optional<HotelTicket> findById(Long id) {
		EntityManager em = emf.createEntityManager();

		try {
			HotelTicket ticket = em.find(HotelTicket.class, id);
			return Optional.ofNullable(ticket);

		} finally {
			em.close();
		}
	}

	/**
	 * Find hotel ticket by email
	 */
	public Optional<HotelTicket> findByEmail(String email) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<HotelTicket> query = em.createQuery(
					"SELECT ht FROM HotelTicket ht WHERE ht.email = :email", HotelTicket.class);
			query.setParameter("email", email);

			HotelTicket ticket = query.getSingleResult();
			return Optional.of(ticket);

		} catch (NoResultException e) {
			return Optional.empty();

		} finally {
			em.close();
		}
	}

	/**
	 * Find all hotel tickets
	 */
	public List<HotelTicket> findAll() {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<HotelTicket> query = em.createQuery(
					"SELECT ht FROM HotelTicket ht ORDER BY ht.createdAt DESC", HotelTicket.class);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find hotel tickets by reservation ID
	 */
	public List<HotelTicket> findByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<HotelTicket> query = em.createQuery(
					"SELECT ht FROM HotelTicket ht WHERE ht.hotelReservation.id = :reservationId ORDER BY ht.createdAt DESC", 
					HotelTicket.class);
			query.setParameter("reservationId", reservationId);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Find hotel tickets by email
	 */
	public List<HotelTicket> findAllByEmail(String email) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<HotelTicket> query = em.createQuery(
					"SELECT ht FROM HotelTicket ht WHERE ht.email = :email ORDER BY ht.createdAt DESC", 
					HotelTicket.class);
			query.setParameter("email", email);
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Search hotel tickets by name (first name or last name)
	 */
	public List<HotelTicket> searchByName(String name) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<HotelTicket> query = em.createQuery(
					"SELECT ht FROM HotelTicket ht WHERE LOWER(ht.firstName) LIKE LOWER(:name) OR LOWER(ht.lastName) LIKE LOWER(:name)", 
					HotelTicket.class);
			query.setParameter("name", "%" + name + "%");
			return query.getResultList();

		} finally {
			em.close();
		}
	}

	/**
	 * Search hotel tickets by phone number
	 */
	public List<HotelTicket> searchByPhoneNumber(String phoneNumber) {
		EntityManager em = emf.createEntityManager();

		try {
			TypedQuery<HotelTicket> query = em.createQuery(
					"SELECT ht FROM HotelTicket ht WHERE ht.phoneNumber LIKE :phone", 
					HotelTicket.class);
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
					"SELECT COUNT(ht) FROM HotelTicket ht WHERE ht.email = :email", Long.class)
					.setParameter("email", email)
					.getSingleResult();

			return count > 0;

		} finally {
			em.close();
		}
	}

	/**
	 * Count all hotel tickets
	 */
	public long count() {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery("SELECT COUNT(ht) FROM HotelTicket ht", Long.class)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	/**
	 * Count hotel tickets by reservation ID
	 */
	public long countByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();

		try {
			return em.createQuery(
					"SELECT COUNT(ht) FROM HotelTicket ht WHERE ht.hotelReservation.id = :reservationId", Long.class)
					.setParameter("reservationId", reservationId)
					.getSingleResult();

		} finally {
			em.close();
		}
	}

	// ========== UPDATE ==========

	/**
	 * Update existing hotel ticket
	 */
	public HotelTicket update(HotelTicket ticket) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			HotelTicket updatedTicket = em.merge(ticket);

			transaction.commit();
			return updatedTicket;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating hotel ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// ========== DELETE ==========

	/**
	 * Delete hotel ticket by ID
	 */
	public boolean deleteById(Long id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			HotelTicket ticket = em.find(HotelTicket.class, id);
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
			throw new RuntimeException("Error deleting hotel ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete hotel ticket entity
	 */
	public void delete(HotelTicket ticket) {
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
			throw new RuntimeException("Error deleting hotel ticket: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete all hotel tickets by reservation ID
	 */
	public int deleteByReservationId(Long reservationId) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery(
					"DELETE FROM HotelTicket ht WHERE ht.hotelReservation.id = :reservationId")
					.setParameter("reservationId", reservationId)
					.executeUpdate();

			transaction.commit();
			return deletedCount;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting hotel tickets by reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	/**
	 * Delete all hotel tickets
	 */
	public int deleteAll() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			int deletedCount = em.createQuery("DELETE FROM HotelTicket ht").executeUpdate();

			transaction.commit();
			return deletedCount;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting all hotel tickets: " + e.getMessage(), e);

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
