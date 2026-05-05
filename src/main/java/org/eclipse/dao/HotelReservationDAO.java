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

public class HotelReservationDAO {

	private EntityManagerFactory emf;

	public HotelReservationDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public HotelReservationDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public HotelReservation save(HotelReservation reservation) {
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
			throw new RuntimeException("Error saving hotel reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<HotelReservation> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			HotelReservation reservation = em.find(HotelReservation.class, id);
			return Optional.ofNullable(reservation);
		} finally {
			em.close();
		}
	}

	public List<HotelReservation> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReservation hr ORDER BY hr.reservationDate DESC", 
					HotelReservation.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReservation> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReservation hr WHERE hr.user = :user ORDER BY hr.reservationDate DESC", 
					HotelReservation.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReservation> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReservation hr WHERE hr.user.id = :userId ORDER BY hr.reservationDate DESC", 
					HotelReservation.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReservation> findByHotel(Hotel hotel) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReservation hr WHERE hr.hotel = :hotel ORDER BY hr.checkInDate", 
					HotelReservation.class)
					.setParameter("hotel", hotel)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReservation> findByStatus(ReservationStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReservation hr WHERE hr.status = :status ORDER BY hr.checkInDate", 
					HotelReservation.class)
					.setParameter("status", status)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReservation> findByUserAndStatusConfirmed(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReservation hr WHERE hr.user = :user AND hr.status = :status ORDER BY hr.reservationDate DESC", 
					HotelReservation.class)
					.setParameter("user", user)
					.setParameter("status", ReservationStatus.CONFIRMED)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReservation> findByCheckInDate(LocalDate checkInDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReservation hr WHERE hr.checkInDate = :date ORDER BY hr.reservationDate DESC", 
					HotelReservation.class)
					.setParameter("date", checkInDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReservation> findByDateRange(LocalDate startDate, LocalDate endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReservation hr WHERE hr.checkInDate >= :start AND hr.checkOutDate <= :end ORDER BY hr.checkInDate", 
					HotelReservation.class)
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
			return em.createQuery("SELECT COUNT(hr) FROM HotelReservation hr", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByStatus(ReservationStatus status) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(hr) FROM HotelReservation hr WHERE hr.status = :status", Long.class)
					.setParameter("status", status)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public BigDecimal getTotalRevenue() {
		EntityManager em = emf.createEntityManager();
		try {
			BigDecimal revenue = em.createQuery(
					"SELECT SUM(hr.totalAmount) FROM HotelReservation hr WHERE hr.status = :status", 
					BigDecimal.class)
					.setParameter("status", ReservationStatus.CONFIRMED)
					.getSingleResult();
			return revenue != null ? revenue : BigDecimal.ZERO;
		} finally {
			em.close();
		}
	}

	// UPDATE
	public HotelReservation update(HotelReservation reservation) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			HotelReservation updated = em.merge(reservation);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating hotel reservation: " + e.getMessage(), e);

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

			HotelReservation reservation = em.find(HotelReservation.class, reservationId);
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

			HotelReservation reservation = em.find(HotelReservation.class, id);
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
			throw new RuntimeException("Error deleting hotel reservation: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<HotelReservation> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<HotelReservation> query = em.createQuery(
					"SELECT hr FROM HotelReservation hr ORDER BY hr.checkInDate", 
					HotelReservation.class);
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
