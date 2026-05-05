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

// ========== FlightReviewService ==========
public class FlightReviewService {

	private FlightReviewDAO reviewDAO;

	public FlightReviewService() {
		this.reviewDAO = new FlightReviewDAO();
	}

	public FlightReviewService(FlightReviewDAO reviewDAO) {
		this.reviewDAO = reviewDAO;
	}

	// CREATE
	public FlightReview createReview(User user, Flight flight, Integer rating, String comment) {
		// Validate inputs
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		if (flight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}

		// Check if user already reviewed this flight
		Optional<FlightReview> existingReview = reviewDAO.findByUserAndFlight(user, flight);
		if (existingReview.isPresent()) {
			throw new IllegalArgumentException("User has already reviewed this flight");
		}

		FlightReview review = new FlightReview(user, flight, rating, comment);
		return reviewDAO.save(review);
	}

	public FlightReview createReview(FlightReview review) {
		if (review == null) {
			throw new IllegalArgumentException("Review cannot be null");
		}
		return reviewDAO.save(review);
	}

	// READ
	public Optional<FlightReview> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid review ID");
		}
		return reviewDAO.findById(id);
	}

	public List<FlightReview> getAllReviews() {
		return reviewDAO.findAll();
	}

	public List<FlightReview> getReviewsByFlight(Flight flight) {
		if (flight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		return reviewDAO.findByFlight(flight);
	}

	public List<FlightReview> getReviewsByFlightId(Long flightId) {
		if (flightId == null || flightId <= 0) {
			throw new IllegalArgumentException("Invalid flight ID");
		}
		return reviewDAO.findByFlightId(flightId);
	}

	public List<FlightReview> getReviewsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reviewDAO.findByUser(user);
	}

	public List<FlightReview> getReviewsByUserId(Long userId) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return reviewDAO.findByUserId(userId);
	}

	public List<FlightReview> getReviewsByRating(Integer rating) {
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}
		return reviewDAO.findByRating(rating);
	}

	public List<FlightReview> getReviewsByRatingRange(Integer minRating, Integer maxRating) {
		if (minRating == null || maxRating == null) {
			throw new IllegalArgumentException("Min and max ratings cannot be null");
		}
		if (minRating < 1 || maxRating > 5 || minRating > maxRating) {
			throw new IllegalArgumentException("Invalid rating range");
		}
		return reviewDAO.findByRatingRange(minRating, maxRating);
	}

	public List<FlightReview> getPositiveReviews() {
		return reviewDAO.findByRatingRange(4, 5);
	}

	public List<FlightReview> getNegativeReviews() {
		return reviewDAO.findByRatingRange(1, 2);
	}

	public List<FlightReview> searchReviews(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return getAllReviews();
		}
		return reviewDAO.searchByComment(keyword);
	}

	public Optional<FlightReview> getUserReviewForFlight(User user, Flight flight) {
		if (user == null || flight == null) {
			throw new IllegalArgumentException("User and flight cannot be null");
		}
		return reviewDAO.findByUserAndFlight(user, flight);
	}

	public long getTotalReviews() {
		return reviewDAO.count();
	}

	public long getReviewCountByFlight(Flight flight) {
		if (flight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		return reviewDAO.countByFlight(flight);
	}

	public long getReviewCountByRating(Integer rating) {
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}
		return reviewDAO.countByRating(rating);
	}

	public Double getAverageRating(Flight flight) {
		if (flight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		return reviewDAO.getAverageRating(flight);
	}

	public Double getAverageRatingByFlightId(Long flightId) {
		if (flightId == null || flightId <= 0) {
			throw new IllegalArgumentException("Invalid flight ID");
		}
		return reviewDAO.getAverageRatingByFlightId(flightId);
	}

	// UPDATE
	public FlightReview updateReview(FlightReview review) {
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
	public boolean hasUserReviewedFlight(User user, Flight flight) {
		if (user == null || flight == null) {
			return false;
		}
		return reviewDAO.findByUserAndFlight(user, flight).isPresent();
	}

	public boolean canUserReview(User user, Flight flight) {
		// User can review if they haven't already reviewed this flight
		return !hasUserReviewedFlight(user, flight);
	}

	// UTILITY
	public void close() {
		if (reviewDAO != null) {
			reviewDAO.close();
		}
	}
}