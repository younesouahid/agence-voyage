package org.eclipse.dao;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.eclipse.model.Circuit;
import org.eclipse.model.CircuitReview;
import org.eclipse.model.Flight;
import org.eclipse.model.FlightReview;
import org.eclipse.model.Hotel;
import org.eclipse.model.HotelReview;
import org.eclipse.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

// ========== FlightReviewDAO ==========
public class FlightReviewDAO {

	private EntityManagerFactory emf;

	public FlightReviewDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public FlightReviewDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public FlightReview save(FlightReview review) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			em.persist(review);
			transaction.commit();
			return review;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error saving flight review: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<FlightReview> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			FlightReview review = em.find(FlightReview.class, id);
			return Optional.ofNullable(review);
		} finally {
			em.close();
		}
	}

	public List<FlightReview> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr ORDER BY fr.reviewDate DESC", 
					FlightReview.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReview> findByFlight(Flight flight) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE fr.flight = :flight ORDER BY fr.reviewDate DESC", 
					FlightReview.class)
					.setParameter("flight", flight)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReview> findByFlightId(Long flightId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE fr.flight.id = :flightId ORDER BY fr.reviewDate DESC", 
					FlightReview.class)
					.setParameter("flightId", flightId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReview> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE fr.user = :user ORDER BY fr.reviewDate DESC", 
					FlightReview.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReview> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE fr.user.id = :userId ORDER BY fr.reviewDate DESC", 
					FlightReview.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReview> findByRating(Integer rating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE fr.rating = :rating ORDER BY fr.reviewDate DESC", 
					FlightReview.class)
					.setParameter("rating", rating)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReview> findByRatingRange(Integer minRating, Integer maxRating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE fr.rating BETWEEN :min AND :max ORDER BY fr.rating DESC", 
					FlightReview.class)
					.setParameter("min", minRating)
					.setParameter("max", maxRating)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReview> findByDateRange(Instant startDate, Instant endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE fr.reviewDate BETWEEN :start AND :end ORDER BY fr.reviewDate DESC", 
					FlightReview.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<FlightReview> searchByComment(String keyword) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE LOWER(fr.comment) LIKE LOWER(:keyword) ORDER BY fr.reviewDate DESC", 
					FlightReview.class)
					.setParameter("keyword", "%" + keyword + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<FlightReview> findByUserAndFlight(User user, Flight flight) {
		EntityManager em = emf.createEntityManager();
		try {
			List<FlightReview> results = em.createQuery(
					"SELECT fr FROM FlightReview fr WHERE fr.user = :user AND fr.flight = :flight", 
					FlightReview.class)
					.setParameter("user", user)
					.setParameter("flight", flight)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(fr) FROM FlightReview fr", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByFlight(Flight flight) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(fr) FROM FlightReview fr WHERE fr.flight = :flight", Long.class)
					.setParameter("flight", flight)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByRating(Integer rating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(fr) FROM FlightReview fr WHERE fr.rating = :rating", Long.class)
					.setParameter("rating", rating)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public Double getAverageRating(Flight flight) {
		EntityManager em = emf.createEntityManager();
		try {
			Double avg = em.createQuery(
					"SELECT AVG(fr.rating) FROM FlightReview fr WHERE fr.flight = :flight", Double.class)
					.setParameter("flight", flight)
					.getSingleResult();
			return avg != null ? avg : 0.0;
		} finally {
			em.close();
		}
	}

	public Double getAverageRatingByFlightId(Long flightId) {
		EntityManager em = emf.createEntityManager();
		try {
			Double avg = em.createQuery(
					"SELECT AVG(fr.rating) FROM FlightReview fr WHERE fr.flight.id = :flightId", Double.class)
					.setParameter("flightId", flightId)
					.getSingleResult();
			return avg != null ? avg : 0.0;
		} finally {
			em.close();
		}
	}

	// UPDATE
	public FlightReview update(FlightReview review) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			FlightReview updated = em.merge(review);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating flight review: " + e.getMessage(), e);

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

			FlightReview review = em.find(FlightReview.class, id);
			if (review != null) {
				em.remove(review);
				transaction.commit();
				return true;
			}

			transaction.commit();
			return false;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error deleting flight review: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<FlightReview> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<FlightReview> query = em.createQuery(
					"SELECT fr FROM FlightReview fr ORDER BY fr.reviewDate DESC", FlightReview.class);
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