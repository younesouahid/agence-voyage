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

public class HotelReservationService {

	private HotelReservationDAO reservationDAO;

	public HotelReservationService() {
		this.reservationDAO = new HotelReservationDAO();
	}

	public HotelReservationService(HotelReservationDAO reservationDAO) {
		this.reservationDAO = reservationDAO;
	}

	// CREATE
	public HotelReservation createReservation(User user, Hotel hotel, LocalDate checkInDate, 
			LocalDate checkOutDate) {

		// Validate inputs
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		if (hotel == null) {
			throw new IllegalArgumentException("Hotel cannot be null");
		}
		if (checkInDate == null || checkOutDate == null) {
			throw new IllegalArgumentException("Check-in and check-out dates cannot be null");
		}
		if (checkInDate.isBefore(LocalDate.now())) {
			throw new IllegalArgumentException("Check-in date cannot be in the past");
		}
		if (checkOutDate.isBefore(checkInDate) || checkOutDate.isEqual(checkInDate)) {
			throw new IllegalArgumentException("Check-out date must be after check-in date");
		}
		
		HotelReservation reservation = new HotelReservation(user, hotel, 
				checkInDate, checkOutDate );
		return reservationDAO.save(reservation);
	}

	public HotelReservation createReservation(HotelReservation reservation) {
		if (reservation == null) {
			throw new IllegalArgumentException("Reservation cannot be null");
		}
		return reservationDAO.save(reservation);
	}

	// READ
	public Optional<HotelReservation> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return reservationDAO.findById(id);
	}

	public List<HotelReservation> getAllReservations() {
		return reservationDAO.findAll();
	}

	public List<HotelReservation> getReservationsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reservationDAO.findByUser(user);
	}

	public List<HotelReservation> getReservationsByUserId(Long userId) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return reservationDAO.findByUserId(userId);
	}

	public List<HotelReservation> getReservationsByHotel(Hotel hotel) {
		if (hotel == null) {
			throw new IllegalArgumentException("Hotel cannot be null");
		}
		return reservationDAO.findByHotel(hotel);
	}

	public List<HotelReservation> getReservationsByStatus(ReservationStatus status) {
		if (status == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		return reservationDAO.findByStatus(status);
	}

	public List<HotelReservation> getConfirmedReservationsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return reservationDAO.findByUserAndStatusConfirmed(user);
	}

	public List<HotelReservation> getReservationsByCheckInDate(LocalDate checkInDate) {
		if (checkInDate == null) {
			throw new IllegalArgumentException("Check-in date cannot be null");
		}
		return reservationDAO.findByCheckInDate(checkInDate);
	}

	public List<HotelReservation> getTodayCheckIns() {
		return reservationDAO.findByCheckInDate(LocalDate.now());
	}

	public List<HotelReservation> getReservationsByDateRange(LocalDate startDate, LocalDate endDate) {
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

	public BigDecimal getTotalRevenue() {
		return reservationDAO.getTotalRevenue();
	}

	// UPDATE
	public HotelReservation updateReservation(HotelReservation reservation) {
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
		Optional<HotelReservation> reservationOpt = reservationDAO.findById(reservationId);
		if (!reservationOpt.isPresent()) {
			return false;
		}

		HotelReservation reservation = reservationOpt.get();
		// Can only cancel if status is CONFIRMED or PENDING and check-in is in the future
		boolean statusOk = reservation.getStatus() == ReservationStatus.CONFIRMED 
				|| reservation.getStatus() == ReservationStatus.PENDING;
		boolean dateOk = reservation.getCheckInDate().isAfter(LocalDate.now());

		return statusOk && dateOk;
	}

	public long calculateNights(HotelReservation reservation) {
		if (reservation == null) {
			throw new IllegalArgumentException("Reservation cannot be null");
		}
		return reservation.getCheckOutDate().toEpochDay() - reservation.getCheckInDate().toEpochDay();
	}

	// UTILITY
	public void close() {
		if (reservationDAO != null) {
			reservationDAO.close();
		}
	}
}
