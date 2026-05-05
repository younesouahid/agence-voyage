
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




public class HotelReviewDAO {
	

	private EntityManagerFactory emf;

	public HotelReviewDAO() {
		this.emf = Persistence.createEntityManagerFactory("jpa-config");
	}

	public HotelReviewDAO(String persistenceUnitName) {
		this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
	}

	// CREATE
	public HotelReview save(HotelReview review) {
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
			throw new RuntimeException("Error saving hotel review: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// READ
	public Optional<HotelReview> findById(Long id) {
		EntityManager em = emf.createEntityManager();
		try {
			HotelReview review = em.find(HotelReview.class, id);
			return Optional.ofNullable(review);
		} finally {
			em.close();
		}
	}

	public List<HotelReview> findAll() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr ORDER BY hr.reviewDate DESC", 
					HotelReview.class)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReview> findByHotel(Hotel hotel) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE hr.hotel = :hotel ORDER BY hr.reviewDate DESC", 
					HotelReview.class)
					.setParameter("hotel", hotel)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReview> findByHotelId(Long hotelId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE hr.hotel.id = :hotelId ORDER BY hr.reviewDate DESC", 
					HotelReview.class)
					.setParameter("hotelId", hotelId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReview> findByUser(User user) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE hr.user = :user ORDER BY hr.reviewDate DESC", 
					HotelReview.class)
					.setParameter("user", user)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReview> findByUserId(Long userId) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE hr.user.id = :userId ORDER BY hr.reviewDate DESC", 
					HotelReview.class)
					.setParameter("userId", userId)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReview> findByRating(Integer rating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE hr.rating = :rating ORDER BY hr.reviewDate DESC", 
					HotelReview.class)
					.setParameter("rating", rating)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReview> findByRatingRange(Integer minRating, Integer maxRating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE hr.rating BETWEEN :min AND :max ORDER BY hr.rating DESC", 
					HotelReview.class)
					.setParameter("min", minRating)
					.setParameter("max", maxRating)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReview> findByDateRange(Instant startDate, Instant endDate) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE hr.reviewDate BETWEEN :start AND :end ORDER BY hr.reviewDate DESC", 
					HotelReview.class)
					.setParameter("start", startDate)
					.setParameter("end", endDate)
					.getResultList();
		} finally {
			em.close();
		}
	}

	public List<HotelReview> searchByComment(String keyword) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE LOWER(hr.comment) LIKE LOWER(:keyword) ORDER BY hr.reviewDate DESC", 
					HotelReview.class)
					.setParameter("keyword", "%" + keyword + "%")
					.getResultList();
		} finally {
			em.close();
		}
	}

	public Optional<HotelReview> findByUserAndHotel(User user, Hotel hotel) {
		EntityManager em = emf.createEntityManager();
		try {
			List<HotelReview> results = em.createQuery(
					"SELECT hr FROM HotelReview hr WHERE hr.user = :user AND hr.hotel = :hotel", 
					HotelReview.class)
					.setParameter("user", user)
					.setParameter("hotel", hotel)
					.getResultList();
			return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
		} finally {
			em.close();
		}
	}

	public long count() {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery("SELECT COUNT(hr) FROM HotelReview hr", Long.class)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByHotel(Hotel hotel) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(hr) FROM HotelReview hr WHERE hr.hotel = :hotel", Long.class)
					.setParameter("hotel", hotel)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public long countByRating(Integer rating) {
		EntityManager em = emf.createEntityManager();
		try {
			return em.createQuery(
					"SELECT COUNT(hr) FROM HotelReview hr WHERE hr.rating = :rating", Long.class)
					.setParameter("rating", rating)
					.getSingleResult();
		} finally {
			em.close();
		}
	}

	public Double getAverageRating(Hotel hotel) {
		EntityManager em = emf.createEntityManager();
		try {
			Double avg = em.createQuery(
					"SELECT AVG(hr.rating) FROM HotelReview hr WHERE hr.hotel = :hotel", Double.class)
					.setParameter("hotel", hotel)
					.getSingleResult();
			return avg != null ? avg : 0.0;
		} finally {
			em.close();
		}
	}

	public Double getAverageRatingByHotelId(Long hotelId) {
		EntityManager em = emf.createEntityManager();
		try {
			Double avg = em.createQuery(
					"SELECT AVG(hr.rating) FROM HotelReview hr WHERE hr.hotel.id = :hotelId", Double.class)
					.setParameter("hotelId", hotelId)
					.getSingleResult();
			return avg != null ? avg : 0.0;
		} finally {
			em.close();
		}
	}

	// UPDATE
	public HotelReview update(HotelReview review) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction transaction = null;

		try {
			transaction = em.getTransaction();
			transaction.begin();
			HotelReview updated = em.merge(review);
			transaction.commit();
			return updated;

		} catch (Exception e) {
			if (transaction != null && transaction.isActive()) {
				transaction.rollback();
			}
			throw new RuntimeException("Error updating hotel review: " + e.getMessage(), e);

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

			HotelReview review = em.find(HotelReview.class, id);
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
			throw new RuntimeException("Error deleting hotel review: " + e.getMessage(), e);

		} finally {
			em.close();
		}
	}

	// UTILITY
	public List<HotelReview> findPaginated(int pageNumber, int pageSize) {
		EntityManager em = emf.createEntityManager();
		try {
			TypedQuery<HotelReview> query = em.createQuery(
					"SELECT hr FROM HotelReview hr ORDER BY hr.reviewDate DESC", HotelReview.class);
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
