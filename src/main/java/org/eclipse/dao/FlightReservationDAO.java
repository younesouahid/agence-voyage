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

// ========== FlightReservationDAO ==========
public class FlightReservationDAO {

	private EntityManagerFactory emf;

	public FlightReservationDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public FlightReservationDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public FlightReservation save(FlightReservation reservation) {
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
			throw new RuntimeException("Error saving flight reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<FlightReservation> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			FlightReservation reservation = em.find(FlightReservation.class, id);
			return Optional.ofNullable(reservation);
		} finally {
			em.close();
		}
	}

	public List<FlightReservation> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReservation fr ORDER BY fr.reservationDate DESC", 
					FlightReservation.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReservation> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReservation fr WHERE fr.user = :user ORDER BY fr.reservationDate DESC", 
					FlightReservation.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReservation> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReservation fr WHERE fr.user.id = :userId ORDER BY fr.reservationDate DESC", 
					FlightReservation.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReservation> findByFlight(Flight flight) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReservation fr WHERE fr.flight = :flight ORDER BY fr.reservationDate DESC", 
					FlightReservation.class)
					.setParameter("flight", flight)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReservation> findByStatus(ReservationStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReservation fr WHERE fr.status = :status ORDER BY fr.reservationDate DESC", 
					FlightReservation.class)
					.setParameter("status", status)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReservation> findByUserAndStatusConfirmed(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReservation fr WHERE fr.user = :user AND fr.status = :status ORDER BY fr.reservationDate DESC", 
					FlightReservation.class)
					.setParameter("user", user)
					.setParameter("status", ReservationStatus.CONFIRMED)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReservation> findByDateRange(Instant startDate, Instant endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReservation fr WHERE fr.reservationDate BETWEEN :start AND :end ORDER BY fr.reservationDate DESC", 
					FlightReservation.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(fr) FROM FlightReservation fr", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByStatus(ReservationStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(fr) FROM FlightReservation fr WHERE fr.status = :status", Long.class)
					.setParameter("status", status)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(fr) FROM FlightReservation fr WHERE fr.user = :user", Long.class)
					.setParameter("user", user)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public BigDecimal getTotalRevenue() {
		EntityManager em = emf.createEntityManager();
		try {
			BigDecimal revenue = em.createQuery(
					"SELECT SUM(fr.totalAmount) FROM FlightReservation fr WHERE fr.status = :status", 
					BigDecimal.class)
					.setParameter("status", ReservationStatus.CONFIRMED)
					.getSingleResult();
			return revenue != null ? revenue : BigDecimal.ZERO;
		} finally {
			em.close();
		}
	}

	// UPDATE
	public FlightReservation update(FlightReservation reservation) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			FlightReservation updated = em.merge(reservation);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating flight reservation: " + e.getMessage(), e);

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

			FlightReservation reservation = em.find(FlightReservation.class, reservationId);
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

			FlightReservation reservation = em.find(FlightReservation.class, id);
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
			throw new RuntimeException("Error deleting flight reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<FlightReservation> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<FlightReservation> query = em.createQuery(
					"SELECT fr FROM FlightReservation fr ORDER BY fr.reservationDate DESC", 
					FlightReservation.class);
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