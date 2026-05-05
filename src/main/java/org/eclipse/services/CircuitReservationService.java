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

public class CircuitReservationService {

	private CircuitReservationDAO reservationDAO;

	public CircuitReservationService() {
		this.reservationDAO = new CircuitReservationDAO();
	}

	public CircuitReservationService(CircuitReservationDAO reservationDAO) {
		this.reservationDAO = reservationDAO;
	}

	// CREATE
	public CircuitReservation createReservation(User user, Circuit circuit) {
		// Validate inputs
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}

		// Check if circuit start date is in the future
		if (circuit.getStartDate().isBefore(LocalDate.now())) {
			throw new IllegalArgumentException("Circuit start date has already passed");
		}

	
		CircuitReservation reservation = new CircuitReservation(user, circuit);
		return reservationDAO.save(reservation);
	}

	public CircuitReservation createReservation(CircuitReservation reservation) {
		if (reservation == null) {
			throw new IllegalArgumentException("Reservation cannot be null");
		}
		return reservationDAO.save(reservation);
	}

	// READ
	public Optional<CircuitReservation> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return reservationDAO.findById(id);
	}

	public List<CircuitReservation> getAllReservations() {
		return reservationDAO.findAll();
	}

	public List<CircuitReservation> getReservationsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reservationDAO.findByUser(user);
	}

	public List<CircuitReservation> getReservationsByUserId(Long userId) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return reservationDAO.findByUserId(userId);
	}

	public List<CircuitReservation> getReservationsByCircuit(Circuit circuit) {
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}
		return reservationDAO.findByCircuit(circuit);
	}

	public List<CircuitReservation> getReservationsByStatus(ReservationStatus status) {
		if (status == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		return reservationDAO.findByStatus(status);
	}

	public List<CircuitReservation> getConfirmedReservationsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reservationDAO.findByUserAndStatusConfirmed(user);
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

	public long getCircuitBookingCount(Circuit circuit) {
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}
		return reservationDAO.countByCircuit(circuit);
	}

	public BigDecimal getTotalRevenue() {
		return reservationDAO.getTotalRevenue();
	}

	// UPDATE
	public CircuitReservation updateReservation(CircuitReservation reservation) {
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
		Optional<CircuitReservation> reservationOpt = reservationDAO.findById(reservationId);
		if (!reservationOpt.isPresent()) {
			return false;
		}

		CircuitReservation reservation = reservationOpt.get();
		// Can only cancel if status is CONFIRMED or PENDING and circuit hasn't started
		boolean statusOk = reservation.getStatus() == ReservationStatus.CONFIRMED 
				|| reservation.getStatus() == ReservationStatus.PENDING;
		boolean dateOk = reservation.getCircuit().getStartDate().isAfter(LocalDate.now());

		return statusOk && dateOk;
	}

	
	// UTILITY
	public void close() {
		if (reservationDAO != null) {
			reservationDAO.close();
		}
	}
}
