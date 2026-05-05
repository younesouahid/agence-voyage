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



public class CircuitReviewDAO {

	private EntityManagerFactory emf;

	public CircuitReviewDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public CircuitReviewDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public CircuitReview save(CircuitReview review) {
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
			throw new RuntimeException("Error saving circuit review: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<CircuitReview> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			CircuitReview review = em.find(CircuitReview.class, id);
			return Optional.ofNullable(review);
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr ORDER BY cr.reviewDate DESC", 
					CircuitReview.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> findByCircuit(Circuit circuit) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE cr.circuit = :circuit ORDER BY cr.reviewDate DESC", 
					CircuitReview.class)
					.setParameter("circuit", circuit)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> findByCircuitId(Long circuitId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE cr.circuit.id = :circuitId ORDER BY cr.reviewDate DESC", 
					CircuitReview.class)
					.setParameter("circuitId", circuitId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE cr.user = :user ORDER BY cr.reviewDate DESC", 
					CircuitReview.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE cr.user.id = :userId ORDER BY cr.reviewDate DESC", 
					CircuitReview.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> findByRating(Integer rating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE cr.rating = :rating ORDER BY cr.reviewDate DESC", 
					CircuitReview.class)
					.setParameter("rating", rating)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> findByRatingRange(Integer minRating, Integer maxRating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE cr.rating BETWEEN :min AND :max ORDER BY cr.rating DESC", 
					CircuitReview.class)
					.setParameter("min", minRating)
					.setParameter("max", maxRating)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> findByDateRange(Instant startDate, Instant endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE cr.reviewDate BETWEEN :start AND :end ORDER BY cr.reviewDate DESC", 
					CircuitReview.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<CircuitReview> searchByComment(String keyword) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE LOWER(cr.comment) LIKE LOWER(:keyword) ORDER BY cr.reviewDate DESC", 
					CircuitReview.class)
					.setParameter("keyword", "%" + keyword + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<CircuitReview> findByUserAndCircuit(User user, Circuit circuit) {
		EntityManager em = emf.createEntityManager();
		try {
			List<CircuitReview> results = em.createQuery(
					"SELECT cr FROM CircuitReview cr WHERE cr.user = :user AND cr.circuit = :circuit", 
					CircuitReview.class)
					.setParameter("user", user)
					.setParameter("circuit", circuit)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(cr) FROM CircuitReview cr", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByCircuit(Circuit circuit) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(cr) FROM CircuitReview cr WHERE cr.circuit = :circuit", Long.class)
					.setParameter("circuit", circuit)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByRating(Integer rating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(cr) FROM CircuitReview cr WHERE cr.rating = :rating", Long.class)
					.setParameter("rating", rating)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public Double getAverageRating(Circuit circuit) {
		EntityManager em = emf.createEntityManager();
		try {
			Double avg = em.createQuery(
					"SELECT AVG(cr.rating) FROM CircuitReview cr WHERE cr.circuit = :circuit", Double.class)
					.setParameter("circuit", circuit)
					.getSingleResult();
			return avg != null ? avg : 0.0;
		} finally {
			em.close();
		}
	}

	public Double getAverageRatingByCircuitId(Long circuitId) {
		EntityManager em = emf.createEntityManager();
		try {
			Double avg = em.createQuery(
					"SELECT AVG(cr.rating) FROM CircuitReview cr WHERE cr.circuit.id = :circuitId", Double.class)
					.setParameter("circuitId", circuitId)
					.getSingleResult();
			return avg != null ? avg : 0.0;
		} finally {
			em.close();
		}
	}

	// UPDATE
	public CircuitReview update(CircuitReview review) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			CircuitReview updated = em.merge(review);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating circuit review: " + e.getMessage(), e);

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

			CircuitReview review = em.find(CircuitReview.class, id);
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
			throw new RuntimeException("Error deleting circuit review: " + e.getMessage(), e);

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
			