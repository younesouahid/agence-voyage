package org.eclipse.dao;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.eclipse.enums.ReservationStatus;
import org.eclipse.model.Circuit;
import org.eclipse.model.CircuitReservation;
import org.eclipse.model.Flight;
import org.eclipse.model.FlightReservation;
import org.eclipse.model.Hotel;
import org.eclipse.model.HotelReservation;
import org.eclipse.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class CircuitReservationDAO {

	private EntityManagerFactory emf;

	public CircuitReservationDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public CircuitReservationDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public CircuitReservation save(CircuitReservation reservation) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			em.persist(reservation);
			transaction.commit();
			return reservation;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving circuit reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<CircuitReservation> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			CircuitReservation reservation = em.find(CircuitReservation.class, id);
			return Optional.ofNullable(reservation);
		} finally {
			em.close();
		}
	}

	public List<CircuitReservation> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReservation cr ORDER BY cr.reservationDate DESC", 
					CircuitReservation.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReservation> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReservation cr WHERE cr.user = :user ORDER BY cr.reservationDate DESC", 
					CircuitReservation.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReservation> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReservation cr WHERE cr.user.id = :userId ORDER BY cr.reservationDate DESC", 
					CircuitReservation.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReservation> findByCircuit(Circuit circuit) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReservation cr WHERE cr.circuit = :circuit ORDER BY cr.reservationDate DESC", 
					CircuitReservation.class)
					.setParameter("circuit", circuit)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReservation> findByStatus(ReservationStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReservation cr WHERE cr.status = :status ORDER BY cr.reservationDate DESC", 
					CircuitReservation.class)
					.setParameter("status", status)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReservation> findByUserAndStatusConfirmed(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReservation cr WHERE cr.user = :user AND cr.status = :status ORDER BY cr.reservationDate DESC", 
					CircuitReservation.class)
					.setParameter("user", user)
					.setParameter("status", ReservationStatus.CONFIRMED)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(cr) FROM CircuitReservation cr", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByStatus(ReservationStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(cr) FROM CircuitReservation cr WHERE cr.status = :status", Long.class)
					.setParameter("status", status)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByCircuit(Circuit circuit) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(cr) FROM CircuitReservation cr WHERE cr.circuit = :circuit", Long.class)
					.setParameter("circuit", circuit)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public BigDecimal getTotalRevenue() {
		EntityManager em = emf.createEntityManager();
		try {
			BigDecimal revenue = em.createQuery(
					"SELECT SUM(cr.totalAmount) FROM CircuitReservation cr WHERE cr.status = :status", 
					BigDecimal.class)
					.setParameter("status", ReservationStatus.CONFIRMED)
					.getSingleResult();
			return revenue != null ? revenue : BigDecimal.ZERO;
		} finally {
			em.close();
		}
	}

	// UPDATE
	public CircuitReservation update(CircuitReservation reservation) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			CircuitReservation updated = em.merge(reservation);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating circuit reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	public void updateStatus(Long reservationId, ReservationStatus newStatus) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			CircuitReservation reservation = em.find(CircuitReservation.class, reservationId);
			if (reservation != null) {
				reservation.setStatus(newStatus);
				em.merge(reservation);
			}

			transaction.commit();

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating status: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// DELETE
	public boolean delete(Long id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();

			CircuitReservation reservation = em.find(CircuitReservation.class, id);
			if (reservation != null) {
				em.remove(reservation);
				transaction.commit();
				return true;
			}

			transaction.commit();
			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting circuit reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<CircuitReservation> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<CircuitReservation> query = em.createQuery(
					"SELECT cr FROM CircuitReservation cr ORDER BY cr.reservationDate DESC", 
					CircuitReservation.class);
			query.setFirstResult((pageNumber - 1) * pageSize);
			query.setMaxResults(pageSize);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	public void close() {
		if (emf != null && emf.isOpen()) {
			emf.close();
		}
	}
}
