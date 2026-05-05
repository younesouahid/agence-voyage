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

public class HotelReviewService {

	private HotelReviewDAO reviewDAO;

	public HotelReviewService() {
		this.reviewDAO = new HotelReviewDAO();
	}

	public HotelReviewService(HotelReviewDAO reviewDAO) {
		this.reviewDAO = reviewDAO;
	}

	// CREATE
	public HotelReview createReview(User user, Hotel hotel, Integer rating, String comment) {
		// Validate inputs
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		if (hotel == null) {
			throw new IllegalArgumentException("Hotel cannot be null");
		}
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}

		// Check if user already reviewed this hotel
		Optional<HotelReview> existingReview = reviewDAO.findByUserAndHotel(user, hotel);
		if (existingReview.isPresent()) {
			throw new IllegalArgumentException("User has already reviewed this hotel");
		}

		HotelReview review = new HotelReview(user, hotel, rating, comment);
		return reviewDAO.save(review);
	}

	public HotelReview createReview(HotelReview review) {
		if (review == null) {
			throw new IllegalArgumentException("Review cannot be null");
		}
		return reviewDAO.save(review);
	}

	// READ
	public Optional<HotelReview> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid review ID");
		}
		return reviewDAO.findById(id);
	}

	public List<HotelReview> getAllReviews() {
		return reviewDAO.findAll();
	}

	public List<HotelReview> getReviewsByHotel(Hotel hotel) {
		if (hotel == null) {
			throw new IllegalArgumentException("Hotel cannot be null");
		}
		return reviewDAO.findByHotel(hotel);
	}

	public List<HotelReview> getReviewsByHotelId(Long hotelId) {
		if (hotelId == null || hotelId <= 0) {
			throw new IllegalArgumentException("Invalid hotel ID");
		}
		return reviewDAO.findByHotelId(hotelId);
	}

	public List<HotelReview> getReviewsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reviewDAO.findByUser(user);
	}

	public List<HotelReview> getReviewsByUserId(Long userId) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return reviewDAO.findByUserId(userId);
	}

	public List<HotelReview> getReviewsByRating(Integer rating) {
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}
		return reviewDAO.findByRating(rating);
	}

	public List<HotelReview> getReviewsByRatingRange(Integer minRating, Integer maxRating) {
		if (minRating == null || maxRating == null) {
			throw new IllegalArgumentException("Min and max ratings cannot be null");
		}
		if (minRating < 1 || maxRating > 5 || minRating > maxRating) {
			throw new IllegalArgumentException("Invalid rating range");
		}
		return reviewDAO.findByRatingRange(minRating, maxRating);
	}

	public List<HotelReview> getPositiveReviews() {
		return reviewDAO.findByRatingRange(4, 5);
	}

	public List<HotelReview> getNegativeReviews() {
		return reviewDAO.findByRatingRange(1, 2);
	}

	public List<HotelReview> searchReviews(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return getAllReviews();
		}
		return reviewDAO.searchByComment(keyword);
	}

	public Optional<HotelReview> getUserReviewForHotel(User user, Hotel hotel) {
		if (user == null || hotel == null) {
			throw new IllegalArgumentException("User and hotel cannot be null");
		}
		return reviewDAO.findByUserAndHotel(user, hotel);
	}

	public long getTotalReviews() {
		return reviewDAO.count();
	}

	public long getReviewCountByHotel(Hotel hotel) {
		if (hotel == null) {
			throw new IllegalArgumentException("Hotel cannot be null");
		}
		return reviewDAO.countByHotel(hotel);
	}

	public long getReviewCountByRating(Integer rating) {
		if (rating == null || rating < 1 || rating > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}
		return reviewDAO.countByRating(rating);
	}

	public Double getAverageRating(Hotel hotel) {
		if (hotel == null) {
			throw new IllegalArgumentException("Hotel cannot be null");
		}
		return reviewDAO.getAverageRating(hotel);
	}

	public Double getAverageRatingByHotelId(Long hotelId) {
		if (hotelId == null || hotelId <= 0) {
			throw new IllegalArgumentException("Invalid hotel ID");
		}
		return reviewDAO.getAverageRatingByHotelId(hotelId);
	}

	// UPDATE
	public HotelReview updateReview(HotelReview review) {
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
	public boolean hasUserReviewedHotel(User user, Hotel hotel) {
		if (user == null || hotel == null) {
			return false;
		}
		return reviewDAO.findByUserAndHotel(user, hotel).isPresent();
	}

	public boolean canUserReview(User user, Hotel hotel) {
		// User can review if they haven't already reviewed this hotel
		return !hasUserReviewedHotel(user, hotel);
	}

	// UTILITY
	public void close() {
		if (reviewDAO != null) {
			reviewDAO.close();
		}
	}
}
