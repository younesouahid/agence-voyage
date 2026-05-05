package org.eclipse.services;

import java.util.List;
import java.util.Optional;

import org.eclipse.dao.FlightTicketDAO;
import org.eclipse.model.FlightReservation;
import org.eclipse.model.FlightTicket;

/**
 * FlightTicketService - Service layer for FlightTicket entity
 * Provides business logic for flight ticket management operations (CRUD)
 */
public class FlightTicketService {

	private FlightTicketDAO flightTicketDAO;

	// Constructor
	public FlightTicketService() {
		this.flightTicketDAO = new FlightTicketDAO();
	}

	// Constructor with custom DAO (for testing or custom persistence unit)
	public FlightTicketService(FlightTicketDAO flightTicketDAO) {
		this.flightTicketDAO = flightTicketDAO;
	}

	// ========== CREATE OPERATIONS ==========

	/**
	 * Create a new flight ticket
	 */
	public FlightTicket createFlightTicket(FlightTicket ticket) {
		validateFlightTicket(ticket);
		return flightTicketDAO.save(ticket);
	}

	/**
	 * Create a new flight ticket with details
	 */
	public FlightTicket createFlightTicket(FlightReservation flightReservation, String firstName, 
											String lastName, String phoneNumber, String email) {
		FlightTicket ticket = new FlightTicket(flightReservation, firstName, lastName, phoneNumber, email);
		validateFlightTicket(ticket);
		return flightTicketDAO.save(ticket);
	}

	// ========== READ OPERATIONS ==========

	/**
	 * Find flight ticket by ID
	 */
	public Optional<FlightTicket> getFlightTicketById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		return flightTicketDAO.findById(id);
	}

	/**
	 * Find flight ticket by email
	 */
	public Optional<FlightTicket> getFlightTicketByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		return flightTicketDAO.findByEmail(email);
	}

	/**
	 * Get all flight tickets
	 */
	public List<FlightTicket> getAllFlightTickets() {
		return flightTicketDAO.findAll();
	}

	/**
	 * Get all flight tickets by reservation ID
	 */
	public List<FlightTicket> getFlightTicketsByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return flightTicketDAO.findByReservationId(reservationId);
	}

	/**
	 * Get all flight tickets by email
	 */
	public List<FlightTicket> getAllFlightTicketsByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		return flightTicketDAO.findAllByEmail(email);
	}

	/**
	 * Search flight tickets by name
	 */
	public List<FlightTicket> searchFlightTicketsByName(String name) {
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Search name cannot be null or empty");
		}
		return flightTicketDAO.searchByName(name);
	}

	/**
	 * Search flight tickets by phone number
	 */
	public List<FlightTicket> searchFlightTicketsByPhoneNumber(String phoneNumber) {
		if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("Phone number cannot be null or empty");
		}
		return flightTicketDAO.searchByPhoneNumber(phoneNumber);
	}

	/**
	 * Check if email exists
	 */
	public boolean isEmailExists(String email) {
		if (email == null || email.trim().isEmpty()) {
			return false;
		}
		return flightTicketDAO.emailExists(email);
	}

	/**
	 * Get total flight ticket count
	 */
	public long getTotalFlightTicketCount() {
		return flightTicketDAO.count();
	}

	/**
	 * Get flight ticket count by reservation ID
	 */
	public long getFlightTicketCountByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return flightTicketDAO.countByReservationId(reservationId);
	}

	// ========== UPDATE OPERATIONS ==========

	/**
	 * Update existing flight ticket
	 */
	public FlightTicket updateFlightTicket(FlightTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Flight ticket cannot be null");
		}
		if (ticket.getId() == null || ticket.getId() <= 0) {
			throw new IllegalArgumentException("Flight ticket must have a valid ID to be updated");
		}
		
		// Verify ticket exists
		Optional<FlightTicket> existingTicket = flightTicketDAO.findById(ticket.getId());
		if (!existingTicket.isPresent()) {
			throw new IllegalArgumentException("Flight ticket with ID " + ticket.getId() + " not found");
		}
		
		validateFlightTicket(ticket);
		return flightTicketDAO.update(ticket);
	}

	/**
	 * Update flight ticket details
	 */
	public FlightTicket updateFlightTicketDetails(Long ticketId, String firstName, String lastName, 
												   String phoneNumber, String email) {
		if (ticketId == null || ticketId <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		
		Optional<FlightTicket> optionalTicket = flightTicketDAO.findById(ticketId);
		if (!optionalTicket.isPresent()) {
			throw new IllegalArgumentException("Flight ticket with ID " + ticketId + " not found");
		}
		
		FlightTicket ticket = optionalTicket.get();
		if (firstName != null && !firstName.trim().isEmpty()) {
			ticket.setFirstName(firstName);
		}
		if (lastName != null && !lastName.trim().isEmpty()) {
			ticket.setLastName(lastName);
		}
		if (phoneNumber != null) {
			ticket.setPhoneNumber(phoneNumber);
		}
		if (email != null && !email.trim().isEmpty()) {
			ticket.setEmail(email);
		}
		
		validateFlightTicket(ticket);
		return flightTicketDAO.update(ticket);
	}

	// ========== DELETE OPERATIONS ==========

	/**
	 * Delete flight ticket by ID
	 */
	public boolean deleteFlightTicket(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		return flightTicketDAO.deleteById(id);
	}

	/**
	 * Delete flight ticket entity
	 */
	public void deleteFlightTicket(FlightTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Flight ticket cannot be null");
		}
		flightTicketDAO.delete(ticket);
	}

	/**
	 * Delete all flight tickets by reservation ID
	 */
	public int deleteFlightTicketsByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return flightTicketDAO.deleteByReservationId(reservationId);
	}

	/**
	 * Delete all flight tickets
	 */
	public int deleteAllFlightTickets() {
		return flightTicketDAO.deleteAll();
	}

	// ========== VALIDATION ==========

	/**
	 * Validate flight ticket data
	 */
	private void validateFlightTicket(FlightTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Flight ticket cannot be null");
		}
		
		if (ticket.getFlightReservation() == null) {
			throw new IllegalArgumentException("Flight reservation is required");
		}
		
		if (ticket.getFirstName() == null || ticket.getFirstName().trim().isEmpty()) {
			throw new IllegalArgumentException("First name is required");
		}
		
		if (ticket.getLastName() == null || ticket.getLastName().trim().isEmpty()) {
			throw new IllegalArgumentException("Last name is required");
		}
		
		if (ticket.getEmail() == null || ticket.getEmail().trim().isEmpty()) {
			throw new IllegalArgumentException("Email is required");
		}
		
		// Basic email validation
		if (!ticket.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
			throw new IllegalArgumentException("Invalid email format");
		}
	}

	// ========== UTILITY ==========

	/**
	 * Close DAO resources
	 */
	public void close() {
		if (flightTicketDAO != null) {
			flightTicketDAO.close();
		}
	}
}
