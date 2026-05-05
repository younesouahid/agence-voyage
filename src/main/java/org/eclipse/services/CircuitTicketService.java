package org.eclipse.services;

import java.util.List;
import java.util.Optional;

import org.eclipse.dao.CircuitTicketDAO;
import org.eclipse.model.CircuitReservation;
import org.eclipse.model.CircuitTicket;

/**
 * CircuitTicketService - Service layer for CircuitTicket entity
 * Provides business logic for circuit ticket management operations (CRUD)
 */
public class CircuitTicketService {

	private CircuitTicketDAO circuitTicketDAO;

	// Constructor
	public CircuitTicketService() {
		this.circuitTicketDAO = new CircuitTicketDAO();
	}

	// Constructor with custom DAO (for testing or custom persistence unit)
	public CircuitTicketService(CircuitTicketDAO circuitTicketDAO) {
		this.circuitTicketDAO = circuitTicketDAO;
	}

	// ========== CREATE OPERATIONS ==========

	/**
	 * Create a new circuit ticket
	 */
	public CircuitTicket createCircuitTicket(CircuitTicket ticket) {
		validateCircuitTicket(ticket);
		return circuitTicketDAO.save(ticket);
	}

	/**
	 * Create a new circuit ticket with details
	 */
	public CircuitTicket createCircuitTicket(CircuitReservation circuitReservation, String firstName, 
											  String lastName, String phoneNumber, String email) {
		CircuitTicket ticket = new CircuitTicket(circuitReservation, firstName, lastName, phoneNumber, email);
		validateCircuitTicket(ticket);
		return circuitTicketDAO.save(ticket);
	}

	// ========== READ OPERATIONS ==========

	/**
	 * Find circuit ticket by ID
	 */
	public Optional<CircuitTicket> getCircuitTicketById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		return circuitTicketDAO.findById(id);
	}

	/**
	 * Find circuit ticket by email
	 */
	public Optional<CircuitTicket> getCircuitTicketByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		return circuitTicketDAO.findByEmail(email);
	}

	/**
	 * Get all circuit tickets
	 */
	public List<CircuitTicket> getAllCircuitTickets() {
		return circuitTicketDAO.findAll();
	}

	/**
	 * Get all circuit tickets by reservation ID
	 */
	public List<CircuitTicket> getCircuitTicketsByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return circuitTicketDAO.findByReservationId(reservationId);
	}

	/**
	 * Get all circuit tickets by email
	 */
	public List<CircuitTicket> getAllCircuitTicketsByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		return circuitTicketDAO.findAllByEmail(email);
	}

	/**
	 * Search circuit tickets by name
	 */
	public List<CircuitTicket> searchCircuitTicketsByName(String name) {
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Search name cannot be null or empty");
		}
		return circuitTicketDAO.searchByName(name);
	}

	/**
	 * Search circuit tickets by phone number
	 */
	public List<CircuitTicket> searchCircuitTicketsByPhoneNumber(String phoneNumber) {
		if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("Phone number cannot be null or empty");
		}
		return circuitTicketDAO.searchByPhoneNumber(phoneNumber);
	}

	/**
	 * Check if email exists
	 */
	public boolean isEmailExists(String email) {
		if (email == null || email.trim().isEmpty()) {
			return false;
		}
		return circuitTicketDAO.emailExists(email);
	}

	/**
	 * Get total circuit ticket count
	 */
	public long getTotalCircuitTicketCount() {
		return circuitTicketDAO.count();
	}

	/**
	 * Get circuit ticket count by reservation ID
	 */
	public long getCircuitTicketCountByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return circuitTicketDAO.countByReservationId(reservationId);
	}

	// ========== UPDATE OPERATIONS ==========

	/**
	 * Update existing circuit ticket
	 */
	public CircuitTicket updateCircuitTicket(CircuitTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Circuit ticket cannot be null");
		}
		if (ticket.getId() == null || ticket.getId() <= 0) {
			throw new IllegalArgumentException("Circuit ticket must have a valid ID to be updated");
		}
		
		// Verify ticket exists
		Optional<CircuitTicket> existingTicket = circuitTicketDAO.findById(ticket.getId());
		if (!existingTicket.isPresent()) {
			throw new IllegalArgumentException("Circuit ticket with ID " + ticket.getId() + " not found");
		}
		
		validateCircuitTicket(ticket);
		return circuitTicketDAO.update(ticket);
	}

	/**
	 * Update circuit ticket details
	 */
	public CircuitTicket updateCircuitTicketDetails(Long ticketId, String firstName, String lastName, 
													String phoneNumber, String email) {
		if (ticketId == null || ticketId <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		
		Optional<CircuitTicket> optionalTicket = circuitTicketDAO.findById(ticketId);
		if (!optionalTicket.isPresent()) {
			throw new IllegalArgumentException("Circuit ticket with ID " + ticketId + " not found");
		}
		
		CircuitTicket ticket = optionalTicket.get();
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
		
		validateCircuitTicket(ticket);
		return circuitTicketDAO.update(ticket);
	}

	// ========== DELETE OPERATIONS ==========

	/**
	 * Delete circuit ticket by ID
	 */
	public boolean deleteCircuitTicket(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		return circuitTicketDAO.deleteById(id);
	}

	/**
	 * Delete circuit ticket entity
	 */
	public void deleteCircuitTicket(CircuitTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Circuit ticket cannot be null");
		}
		circuitTicketDAO.delete(ticket);
	}

	/**
	 * Delete all circuit tickets by reservation ID
	 */
	public int deleteCircuitTicketsByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return circuitTicketDAO.deleteByReservationId(reservationId);
	}

	/**
	 * Delete all circuit tickets
	 */
	public int deleteAllCircuitTickets() {
		return circuitTicketDAO.deleteAll();
	}

	// ========== VALIDATION ==========

	/**
	 * Validate circuit ticket data
	 */
	private void validateCircuitTicket(CircuitTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Circuit ticket cannot be null");
		}
		
		if (ticket.getCircuitReservation() == null) {
			throw new IllegalArgumentException("Circuit reservation is required");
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
		if (circuitTicketDAO != null) {
			circuitTicketDAO.close();
		}
	}
}
