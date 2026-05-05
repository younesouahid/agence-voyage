package org.eclipse.services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.eclipse.dao.CircuitDAO;
import org.eclipse.dao.DestinationDAO;
import org.eclipse.dao.FlightDAO;
import org.eclipse.dao.HotelDAO;
import org.eclipse.model.Circuit;
import org.eclipse.model.Destination;
import org.eclipse.model.Flight;
import org.eclipse.model.Hotel;

public class CircuitService {

	private CircuitDAO circuitDAO;

	public CircuitService() {
		this.circuitDAO = new CircuitDAO();
	}

	public CircuitService(CircuitDAO circuitDAO) {
		this.circuitDAO = circuitDAO;
	}

	// CREATE
	public Circuit createCircuit(String name, String description, Integer duration, 
			BigDecimal price, LocalDate startDate, String imgaeUrl, String country) {

		// Validate inputs
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Circuit name cannot be empty");
		}
		if (duration == null || duration <= 0) {
			throw new IllegalArgumentException("Duration must be greater than zero");
		}
		if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Price must be greater than zero");
		}
		if (startDate == null) {
			throw new IllegalArgumentException("Start date cannot be null");
		}
		if (startDate.isBefore(LocalDate.now())) {
			throw new IllegalArgumentException("Start date cannot be in the past");
		}

		Circuit circuit = new Circuit(name, description, duration, price, startDate, imgaeUrl,country);
		return circuitDAO.save(circuit);
	}

	public Circuit createCircuit(Circuit circuit) {
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}
		return circuitDAO.save(circuit);
	}

	// READ
	public Optional<Circuit> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid circuit ID");
		}
		return circuitDAO.findById(id);
	}

	public List<Circuit> getAllCircuits() {
		return circuitDAO.findAll();
	}

	public List<Circuit> searchCircuits(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return getAllCircuits();
		}
		return circuitDAO.search(keyword);
	}

	public List<Circuit> getCircuitsByDuration(int minDays, int maxDays) {
		if (minDays < 0 || maxDays < 0) {
			throw new IllegalArgumentException("Duration cannot be negative");
		}
		if (maxDays < minDays) {
			throw new IllegalArgumentException("Max duration must be greater than min duration");
		}
		return circuitDAO.findByDuration(minDays, maxDays);
	}

	public List<Circuit> getCircuitsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
		if (minPrice == null || maxPrice == null) {
			throw new IllegalArgumentException("Price range cannot be null");
		}
		if (maxPrice.compareTo(minPrice) < 0) {
			throw new IllegalArgumentException("Max price must be greater than min price");
		}
		return circuitDAO.findByPriceRange(minPrice, maxPrice);
	}

	public List<Circuit> getCircuitsByDestination(Destination destination) {
		if (destination == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}
		return circuitDAO.findByDestination(destination);
	}

	public List<Circuit> getCircuitsByStartDateRange(LocalDate startDate, LocalDate endDate) {
		if (startDate == null || endDate == null) {
			throw new IllegalArgumentException("Start and end dates cannot be null");
		}
		if (endDate.isBefore(startDate)) {
			throw new IllegalArgumentException("End date must be after start date");
		}
		return circuitDAO.findByStartDateRange(startDate, endDate);
	}

	public List<Circuit> getCircuitsByCountry(String country) {
		if (country == null || country.trim().isEmpty()) {
			throw new IllegalArgumentException("Country cannot be empty");
		}
		return circuitDAO.findByCountry(country);
	}

	public long getTotalCircuits() {
		return circuitDAO.count();
	}

	// UPDATE
	public Circuit updateCircuit(Circuit circuit) {
		if (circuit == null) {
			throw new IllegalArgumentException("Circuit cannot be null");
		}
		if (circuit.getId() == null) {
			throw new IllegalArgumentException("Circuit ID cannot be null");
		}

		// Check if circuit exists
		if (!circuitDAO.findById(circuit.getId()).isPresent()) {
			throw new IllegalArgumentException("Circuit not found with ID: " + circuit.getId());
		}

		return circuitDAO.update(circuit);
	}

	

	// DELETE
	public boolean deleteCircuit(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid circuit ID");
		}
		return circuitDAO.delete(id);
	}

	// UTILITY
	public void close() {
		if (circuitDAO != null) {
			circuitDAO.close();
		}
	}
}
