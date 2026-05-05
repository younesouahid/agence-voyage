package org.eclipse.services;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.eclipse.dao.CircuitPaymentDAO;
import org.eclipse.dao.FlightPaymentDAO;
import org.eclipse.dao.HotelPaymentDAO;
import org.eclipse.enums.PaymentStatus;
import org.eclipse.model.CircuitPayment;
import org.eclipse.model.CircuitReservation;
import org.eclipse.model.FlightPayment;
import org.eclipse.model.FlightReservation;
import org.eclipse.model.HotelPayment;
import org.eclipse.model.HotelReservation;
import org.eclipse.model.User;

// ========== FlightPaymentService ==========
public class FlightPaymentService {

	private FlightPaymentDAO paymentDAO;

	public FlightPaymentService() {
		this.paymentDAO = new FlightPaymentDAO();
	}

	public FlightPaymentService(FlightPaymentDAO paymentDAO) {
		this.paymentDAO = paymentDAO;
	}

	// CREATE
	public FlightPayment createPayment(FlightReservation reservation, String paymentMethod) {
		// Validate inputs
		if (reservation == null) {
			throw new IllegalArgumentException("Reservation cannot be null");
		}
		// Check if payment already exists for this reservation
		Optional<FlightPayment> existingPayment = paymentDAO.findByReservation(reservation);
		if (existingPayment.isPresent()) {
			throw new IllegalArgumentException("Payment already exists for this reservation");
		}

		// Generate transaction ID
		String transactionId = generateTransactionId("FLT");

		FlightPayment payment = new FlightPayment(
				reservation,
				reservation.getFlight().getPrice(),
				PaymentStatus.COMPLETED
		);
		payment.setPaymentMethod(paymentMethod);
		payment.setTransactionId(transactionId);

		return paymentDAO.save(payment);
	}

	public FlightPayment createPayment(FlightPayment payment) {
		if (payment == null) {
			throw new IllegalArgumentException("Payment cannot be null");
		}
		return paymentDAO.save(payment);
	}

	// READ
	public Optional<FlightPayment> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid payment ID");
		}
		return paymentDAO.findById(id);
	}

	public Optional<FlightPayment> findByReservation(FlightReservation reservation) {
		if (reservation == null) {
			throw new IllegalArgumentException("Reservation cannot be null");
		}
		return paymentDAO.findByReservation(reservation);
	}

	public Optional<FlightPayment> findByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return paymentDAO.findByReservationId(reservationId);
	}

	public Optional<FlightPayment> findByTransactionId(String transactionId) {
		if (transactionId == null || transactionId.trim().isEmpty()) {
			throw new IllegalArgumentException("Transaction ID cannot be empty");
		}
		return paymentDAO.findByTransactionId(transactionId);
	}

	public List<FlightPayment> getAllPayments() {
		return paymentDAO.findAll();
	}

	public List<FlightPayment> getPaymentsByStatus(PaymentStatus status) {
		if (status == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		return paymentDAO.findByStatus(status);
	}

	public List<FlightPayment> getPaymentsByUser(User user) {
		if (user == null) {
			throw new IllegalArgumentException("User cannot be null");
		}
		return paymentDAO.findByUser(user);
	}

	public List<FlightPayment> getPaymentsByUserId(Long userId) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return paymentDAO.findByUserId(userId);
	}

	public List<FlightPayment> getPaymentsByDateRange(Instant startDate, Instant endDate) {
		if (startDate == null || endDate == null) {
			throw new IllegalArgumentException("Start and end dates cannot be null");
		}
		if (endDate.isBefore(startDate)) {
			throw new IllegalArgumentException("End date must be after start date");
		}
		return paymentDAO.findByDateRange(startDate, endDate);
	}

	public List<FlightPayment> getPaymentsByPaymentMethod(String paymentMethod) {
		if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
			throw new IllegalArgumentException("Payment method cannot be empty");
		}
		return paymentDAO.findByPaymentMethod(paymentMethod);
	}

	public long getTotalPayments() {
		return paymentDAO.count();
	}

	public long getPaymentCountByStatus(PaymentStatus status) {
		if (status == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		return paymentDAO.countByStatus(status);
	}

	public BigDecimal getTotalRevenue() {
		return paymentDAO.getTotalAmountByStatus(PaymentStatus.COMPLETED);
	}

	public BigDecimal getTotalRevenueByStatus(PaymentStatus status) {
		if (status == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		return paymentDAO.getTotalAmountByStatus(status);
	}

	public BigDecimal getUserTotalSpent(Long userId) {
		if (userId == null || userId <= 0) {
			throw new IllegalArgumentException("Invalid user ID");
		}
		return paymentDAO.getTotalAmountByUser(userId);
	}

	// UPDATE
	public FlightPayment updatePayment(FlightPayment payment) {
		if (payment == null) {
			throw new IllegalArgumentException("Payment cannot be null");
		}
		if (payment.getId() == null) {
			throw new IllegalArgumentException("Payment ID cannot be null");
		}

		// Check if payment exists
		if (!paymentDAO.findById(payment.getId()).isPresent()) {
			throw new IllegalArgumentException("Payment not found with ID: " + payment.getId());
		}

		return paymentDAO.update(payment);
	}

	public void updateStatus(Long paymentId, PaymentStatus newStatus) {
		if (paymentId == null || paymentId <= 0) {
			throw new IllegalArgumentException("Invalid payment ID");
		}
		if (newStatus == null) {
			throw new IllegalArgumentException("Status cannot be null");
		}
		paymentDAO.updateStatus(paymentId, newStatus);
	}

	public void processPayment(Long paymentId) {
		updateStatus(paymentId, PaymentStatus.COMPLETED);
	}

	public void failPayment(Long paymentId) {
		updateStatus(paymentId, PaymentStatus.FAILED);
	}

	public void refundPayment(Long paymentId) {
		// Validate payment can be refunded
		Optional<FlightPayment> paymentOpt = paymentDAO.findById(paymentId);
		if (!paymentOpt.isPresent()) {
			throw new IllegalArgumentException("Payment not found");
		}

		FlightPayment payment = paymentOpt.get();
		if (payment.getStatus() != PaymentStatus.COMPLETED) {
			throw new IllegalStateException("Only completed payments can be refunded");
		}

		updateStatus(paymentId, PaymentStatus.REFUNDED);
	}

	public void cancelPayment(Long paymentId) {
		updateStatus(paymentId, PaymentStatus.CANCELED);
	}

	// DELETE
	public boolean deletePayment(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid payment ID");
		}
		return paymentDAO.delete(id);
	}

	// BUSINESS LOGIC
	public boolean canRefund(Long paymentId) {
		Optional<FlightPayment> paymentOpt = paymentDAO.findById(paymentId);
		if (!paymentOpt.isPresent()) {
			return false;
		}

		FlightPayment payment = paymentOpt.get();
		return payment.getStatus() == PaymentStatus.COMPLETED;
	}

	public boolean isPaymentCompleted(Long reservationId) {
		Optional<FlightPayment> paymentOpt = paymentDAO.findByReservationId(reservationId);
		if (!paymentOpt.isPresent()) {
			return false;
		}

		return paymentOpt.get().getStatus() == PaymentStatus.COMPLETED;
	}

	// UTILITY
	private String generateTransactionId(String prefix) {
		return prefix + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
	}

	public void close() {
		if (paymentDAO != null) {
			paymentDAO.close();
		}
	}
}