package org.eclipse.services;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.eclipse.dao.CircuitReviewDAO;
import org.eclipse.dao.FlightReviewDAO;
import org.eclipse.dao.HotelReviewDAO;
import org.eclipse.model.Circuit;
import org.eclipse.model.CircuitReview;
import org.eclipse.model.Flight;
import org.eclipse.model.FlightReview;
import org.eclipse.model.Hotel;
import org.eclipse.model.HotelReview;
import org.eclipse.model.User;

public class CircuitReviewService {

	private CircuitReviewDAO reviewDAO;

	public CircuitReviewService() {
		this.reviewDAO = new CircuitReviewDAO();
	}

	public CircuitReviewService(CircuitReviewDAO reviewDAO) {
		this.reviewDAO = reviewDAO;
	}

	// CREATE
	public CircuitReview createReview(User user, Circuit circuit, Integer rating, String comment) {
		// Validate inputs
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}

		// Check if user already reviewed this circuit
		Optional<CircuitReview> existingReview = reviewDAO.findByUserAndCircuit(user, circuit);
		if (existingReview.isPresent()) {
			throw new IllegalArgumentException("User has already reviewed this circuit");
		}

		CircuitReview review = new CircuitReview(user, circuit, rating, comment);
		return reviewDAO.save(review);
	}

	public CircuitReview createReview(CircuitReview review) {
		if (review == null) {
			throw new IllegalArgumentException("Review cannot be null");
		}
		return reviewDAO.save(review);
	}

	// READ
	public Optional<CircuitReview> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid review ID");
		}
		return reviewDAO.findById(id);
	}

	public List<CircuitReview> getAllReviews() {
		return reviewDAO.findAll();
	}

	public List<CircuitReview> getReviewsByCircuit(Circuit circuit) {
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}
		return reviewDAO.findByCircuit(circuit);
	}

	public List<CircuitReview> getReviewsByCircuitId(Long circuitId) {
		if (circuitId == null || circuitId <= 0) {
			throw new IllegalArgumentException("Invalid circuit ID");
		}
		return reviewDAO.findByCircuitId(circuitId);
	}

	public List<CircuitReview> getReviewsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reviewDAO.findByUser(user);
	}

	public List<CircuitReview> getReviewsByUserId(Long userId) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return reviewDAO.findByUserId(userId);
	}

	public List<CircuitReview> getReviewsByRating(Integer rating) {
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}
		return reviewDAO.findByRating(rating);
	}

	public List<CircuitReview> getReviewsByRatingRange(Integer minRating, Integer maxRating) {
		if (minRating == null || maxRating == null) {
			throw new IllegalArgumentException("Min and max ratings cannot be null");
		}
		if (minRating < 1 || maxRating > 5 || minRating > maxRating) {
			throw new IllegalArgumentException("Invalid rating range");
		}
		return reviewDAO.findByRatingRange(minRating, maxRating);
	}

	public List<CircuitReview> getPositiveReviews() {
		return reviewDAO.findByRatingRange(4, 5);
	}

	public List<CircuitReview> getNegativeReviews() {
		return reviewDAO.findByRatingRange(1, 2);
	}

	public List<CircuitReview> searchReviews(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return getAllReviews();
		}
		return reviewDAO.searchByComment(keyword);
	}

	public Optional<CircuitReview> getUserReviewForCircuit(User user, Circuit circuit) {
		if (user == null || circuit == null) {
			throw new IllegalArgumentException("User and circuit cannot be null");
		}
		return reviewDAO.findByUserAndCircuit(user, circuit);
	}

	public long getTotalReviews() {
		return reviewDAO.count();
	}

	public long getReviewCountByCircuit(Circuit circuit) {
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}
		return reviewDAO.countByCircuit(circuit);
	}

	public long getReviewCountByRating(Integer rating) {
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}
		return reviewDAO.countByRating(rating);
	}

	public Double getAverageRating(Circuit circuit) {
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}
		return reviewDAO.getAverageRating(circuit);
	}

	public Double getAverageRatingByCircuitId(Long circuitId) {
		if (circuitId == null || circuitId <= 0) {
			throw new IllegalArgumentException("Invalid circuit ID");
		}
		return reviewDAO.getAverageRatingByCircuitId(circuitId);
	}

	// UPDATE
	public CircuitReview updateReview(CircuitReview review) {
		if (review == null) {
			throw new IllegalArgumentException("Review cannot be null");
		}
		if (review.getId() == null) {
			throw new IllegalArgumentException("Review ID cannot be null");
		}

		// Check if review exists
		if (!reviewDAO.findById(review.getId()).isPresent()) {
			throw new IllegalArgumentException("Review not found with ID: " + review.getId());
		}

		// Validate rating
		if (review.getRating() < 1 || review.getRating() > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}

		return reviewDAO.update(review);
	}

	// DELETE
	public boolean deleteReview(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid review ID");
		}
		return reviewDAO.delete(id);
	}

	// BUSINESS LOGIC
	public boolean hasUserReviewedCircuit(User user, Circuit circuit) {
		if (user == null || circuit == null) {
			return false;
		}
		return reviewDAO.findByUserAndCircuit(user, circuit).isPresent();
	}

	public boolean canUserReview(User user, Circuit circuit) {
		// User can review if they haven't already reviewed this circuit
		return !hasUserReviewedCircuit(user, circuit);
	}

	// UTILITY
	public void close() {
		if (reviewDAO != null) {
			reviewDAO.close();
		}
	}
}
