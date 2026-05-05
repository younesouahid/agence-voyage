package org.eclipse.services;

import java.util.List;
import java.util.Optional;

import org.eclipse.dao.HotelTicketDAO;
import org.eclipse.model.HotelReservation;
import org.eclipse.model.HotelTicket;

/**
 * HotelTicketService - Service layer for HotelTicket entity
 * Provides business logic for hotel ticket management operations (CRUD)
 */
public class HotelTicketService {

	private HotelTicketDAO hotelTicketDAO;

	// Constructor
	public HotelTicketService() {
		this.hotelTicketDAO = new HotelTicketDAO();
	}

	// Constructor with custom DAO (for testing or custom persistence unit)
	public HotelTicketService(HotelTicketDAO hotelTicketDAO) {
		this.hotelTicketDAO = hotelTicketDAO;
	}

	// ========== CREATE OPERATIONS ==========

	/**
	 * Create a new hotel ticket
	 */
	public HotelTicket createHotelTicket(HotelTicket ticket) {
		validateHotelTicket(ticket);
		return hotelTicketDAO.save(ticket);
	}

	/**
	 * Create a new hotel ticket with details
	 */
	public HotelTicket createHotelTicket(HotelReservation hotelReservation, String firstName, 
										  String lastName, String phoneNumber, String email) {
		HotelTicket ticket = new HotelTicket(hotelReservation, firstName, lastName, phoneNumber, email);
		validateHotelTicket(ticket);
		return hotelTicketDAO.save(ticket);
	}

	// ========== READ OPERATIONS ==========

	/**
	 * Find hotel ticket by ID
	 */
	public Optional<HotelTicket> getHotelTicketById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		return hotelTicketDAO.findById(id);
	}

	/**
	 * Find hotel ticket by email
	 */
	public Optional<HotelTicket> getHotelTicketByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		return hotelTicketDAO.findByEmail(email);
	}

	/**
	 * Get all hotel tickets
	 */
	public List<HotelTicket> getAllHotelTickets() {
		return hotelTicketDAO.findAll();
	}

	/**
	 * Get all hotel tickets by reservation ID
	 */
	public List<HotelTicket> getHotelTicketsByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return hotelTicketDAO.findByReservationId(reservationId);
	}

	/**
	 * Get all hotel tickets by email
	 */
	public List<HotelTicket> getAllHotelTicketsByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}
		return hotelTicketDAO.findAllByEmail(email);
	}

	/**
	 * Search hotel tickets by name
	 */
	public List<HotelTicket> searchHotelTicketsByName(String name) {
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Search name cannot be null or empty");
		}
		return hotelTicketDAO.searchByName(name);
	}

	/**
	 * Search hotel tickets by phone number
	 */
	public List<HotelTicket> searchHotelTicketsByPhoneNumber(String phoneNumber) {
		if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
			throw new IllegalArgumentException("Phone number cannot be null or empty");
		}
		return hotelTicketDAO.searchByPhoneNumber(phoneNumber);
	}

	/**
	 * Check if email exists
	 */
	public boolean isEmailExists(String email) {
		if (email == null || email.trim().isEmpty()) {
			return false;
		}
		return hotelTicketDAO.emailExists(email);
	}

	/**
	 * Get total hotel ticket count
	 */
	public long getTotalHotelTicketCount() {
		return hotelTicketDAO.count();
	}

	/**
	 * Get hotel ticket count by reservation ID
	 */
	public long getHotelTicketCountByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return hotelTicketDAO.countByReservationId(reservationId);
	}

	// ========== UPDATE OPERATIONS ==========

	/**
	 * Update existing hotel ticket
	 */
	public HotelTicket updateHotelTicket(HotelTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Hotel ticket cannot be null");
		}
		if (ticket.getId() == null || ticket.getId() <= 0) {
			throw new IllegalArgumentException("Hotel ticket must have a valid ID to be updated");
		}
		
		// Verify ticket exists
		Optional<HotelTicket> existingTicket = hotelTicketDAO.findById(ticket.getId());
		if (!existingTicket.isPresent()) {
			throw new IllegalArgumentException("Hotel ticket with ID " + ticket.getId() + " not found");
		}
		
		validateHotelTicket(ticket);
		return hotelTicketDAO.update(ticket);
	}

	/**
	 * Update hotel ticket details
	 */
	public HotelTicket updateHotelTicketDetails(Long ticketId, String firstName, String lastName, 
												String phoneNumber, String email) {
		if (ticketId == null || ticketId <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		
		Optional<HotelTicket> optionalTicket = hotelTicketDAO.findById(ticketId);
		if (!optionalTicket.isPresent()) {
			throw new IllegalArgumentException("Hotel ticket with ID " + ticketId + " not found");
		}
		
		HotelTicket ticket = optionalTicket.get();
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
		
		validateHotelTicket(ticket);
		return hotelTicketDAO.update(ticket);
	}

	// ========== DELETE OPERATIONS ==========

	/**
	 * Delete hotel ticket by ID
	 */
	public boolean deleteHotelTicket(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid ticket ID");
		}
		return hotelTicketDAO.deleteById(id);
	}

	/**
	 * Delete hotel ticket entity
	 */
	public void deleteHotelTicket(HotelTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Hotel ticket cannot be null");
		}
		hotelTicketDAO.delete(ticket);
	}

	/**
	 * Delete all hotel tickets by reservation ID
	 */
	public int deleteHotelTicketsByReservationId(Long reservationId) {
		if (reservationId == null || reservationId <= 0) {
			throw new IllegalArgumentException("Invalid reservation ID");
		}
		return hotelTicketDAO.deleteByReservationId(reservationId);
	}

	/**
	 * Delete all hotel tickets
	 */
	public int deleteAllHotelTickets() {
		return hotelTicketDAO.deleteAll();
	}

	// ========== VALIDATION ==========

	/**
	 * Validate hotel ticket data
	 */
	private void validateHotelTicket(HotelTicket ticket) {
		if (ticket == null) {
			throw new IllegalArgumentException("Hotel ticket cannot be null");
		}
		
		if (ticket.getHotelReservation() == null) {
			throw new IllegalArgumentException("Hotel reservation is required");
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
		if (hotelTicketDAO != null) {
			hotelTicketDAO.close();
		}
	}
}
