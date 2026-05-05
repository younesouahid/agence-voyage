package org.eclipse.services;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.eclipse.dao.CircuitReservationDAO;
import org.eclipse.dao.FlightReservationDAO;
import org.eclipse.dao.HotelReservationDAO;
import org.eclipse.enums.ReservationStatus;
import org.eclipse.model.Circuit;
import org.eclipse.model.CircuitReservation;
import org.eclipse.model.Flight;
import org.eclipse.model.FlightReservation;
import org.eclipse.model.Hotel;
import org.eclipse.model.HotelReservation;
import org.eclipse.model.User;

// ========== FlightReservationService ==========
public class FlightReservationService {

	private FlightReservationDAO reservationDAO;

	public FlightReservationService() {
		this.reservationDAO = new FlightReservationDAO();
	}

	public FlightReservationService(FlightReservationDAO reservationDAO) {
		this.reservationDAO = reservationDAO;
	}

	// CREATE
	public FlightReservation createReservation(User user, Flight flight) {
		// Validate inputs
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		if (flight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		
		FlightReservation reservation = new FlightReservation(user, flight);
		return reservationDAO.save(reservation);
	}

	public FlightReservation createReservation(FlightReservation reservation) {
		if (reservation == null) {
			throw new IllegalArgumentException("Reservation cannot be null");
		}
		
		return reservationDAO.save(reservation);
	}

	// READ
	public Optional<FlightReservation> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return reservationDAO.findById(id);
	}

	public List<FlightReservation> getAllReservations() {
		return reservationDAO.findAll();
	}

	public List<FlightReservation> getReservationsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reservationDAO.findByUser(user);
	}

	public List<FlightReservation> getReservationsByUserId(Long userId) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return reservationDAO.findByUserId(userId);
	}

	public List<FlightReservation> getReservationsByFlight(Flight flight) {
		if (flight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		return reservationDAO.findByFlight(flight);
	}

	public List<FlightReservation> getReservationsByStatus(ReservationStatus status) {
		if (status == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		return reservationDAO.findByStatus(status);
	}

	public List<FlightReservation> getConfirmedReservationsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reservationDAO.findByUserAndStatusConfirmed(user);
	}

	public List<FlightReservation> getReservationsByDateRange(Instant startDate, Instant endDate) {
		if (startDate == null || endDate == null) {
			throw new IllegalArgumentException("Start and end dates cannot be null");
		}
		if (endDate.isBefore(startDate)) {
			throw new IllegalArgumentException("End date must be after start date");
		}
		return reservationDAO.findByDateRange(startDate, endDate);
	}

	public long getTotalReservations() {
		return reservationDAO.count();
	}

	public long getReservationCountByStatus(ReservationStatus status) {
		if (status == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		return reservationDAO.countByStatus(status);
	}

	public long getUserReservationCount(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reservationDAO.countByUser(user);
	}

	public BigDecimal getTotalRevenue() {
		return reservationDAO.getTotalRevenue();
	}

	// UPDATE
	public FlightReservation updateReservation(FlightReservation reservation) {
		if (reservation == null) {
			throw new IllegalArgumentException("Reservation cannot be null");
		}
		if (reservation.getId() == null) {
			throw new IllegalArgumentException("Reservation ID cannot be null");
		}

		// Check if reservation exists
		if (!reservationDAO.findById(reservation.getId()).isPresent()) {
			throw new IllegalArgumentException("Reservation not found with ID: " + reservation.getId());
		}

		return reservationDAO.update(reservation);
	}

	public void updateStatus(Long reservationId, ReservationStatus newStatus) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		if (newStatus == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		reservationDAO.updateStatus(reservationId, newStatus);
	}

	public void confirmReservation(Long reservationId) {
		updateStatus(reservationId, ReservationStatus.CONFIRMED);
	}

	public void cancelReservation(Long reservationId) {
		updateStatus(reservationId, ReservationStatus.CANCELLED);
	}

	
	// DELETE
	public boolean deleteReservation(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return reservationDAO.delete(id);
	}

	// BUSINESS LOGIC
	public boolean canCancelReservation(Long reservationId) {
		Optional<FlightReservation> reservationOpt = reservationDAO.findById(reservationId);
		if (!reservationOpt.isPresent()) {
			return false;
		}

		FlightReservation reservation = reservationOpt.get();
		// Can only cancel if status is CONFIRMED or PENDING
		return reservation.getStatus() == ReservationStatus.CONFIRMED 
				|| reservation.getStatus() == ReservationStatus.PENDING;
	}

	// UTILITY
	public void close() {
		if (reservationDAO != null) {
			reservationDAO.close();
		}
	}
}