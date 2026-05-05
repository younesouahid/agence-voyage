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

// ========== DestinationService ==========
public class DestinationService {

	private DestinationDAO destinationDAO;

	public DestinationService() {
		this.destinationDAO = new DestinationDAO();
	}

	public DestinationService(DestinationDAO destinationDAO) {
		this.destinationDAO = destinationDAO;
	}

	// CREATE
	public Destination createDestination(String country, String city, String description) {
		// Validate inputs
		if (country == null || country.trim().isEmpty()) {
			throw new IllegalArgumentException("Country cannot be empty");
		}
		if (city == null || city.trim().isEmpty()) {
			throw new IllegalArgumentException("City cannot be empty");
		}

		// Check if destination already exists
		if (destinationDAO.exists(country, city)) {
			throw new IllegalArgumentException("Destination already exists: " + city + ", " + country);
		}

		Destination destination = new Destination(country, city, description);
		return destinationDAO.save(destination);
	}

	public Destination createDestination(Destination destination) {
		if (destination == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}

		// Check if destination already exists
		if (destinationDAO.exists(destination.getCountry(), destination.getCity())) {
			throw new IllegalArgumentException("Destination already exists");
		}

		return destinationDAO.save(destination);
	}

	// READ
	public Optional<Destination> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid destination ID");
		}
		return destinationDAO.findById(id);
	}

	public Optional<Destination> findByCountryAndCity(String country, String city) {
		if (country == null || city == null) {
			throw new IllegalArgumentException("Country and city cannot be null");
		}
		return destinationDAO.findByCountryAndCity(country, city);
	}

	public List<Destination> getAllDestinations() {
		return destinationDAO.findAll();
	}

	public List<Destination> getDestinationsByCountry(String country) {
		if (country == null || country.trim().isEmpty()) {
			throw new IllegalArgumentException("Country cannot be empty");
		}
		return destinationDAO.findByCountry(country);
	}

	public List<Destination> searchDestinations(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return getAllDestinations();
		}
		return destinationDAO.searchDestination(keyword);
	}

	public List<String> getAllCountries() {
		return destinationDAO.getAllCountries();
	}

	public List<String> getCitiesByCountry(String country) {
		if (country == null || country.trim().isEmpty()) {
			throw new IllegalArgumentException("Country cannot be empty");
		}
		return destinationDAO.getCitiesByCountry(country);
	}

	public boolean destinationExists(String country, String city) {
		return destinationDAO.exists(country, city);
	}

	public long getTotalDestinations() {
		return destinationDAO.count();
	}

	// UPDATE
	public Destination updateDestination(Destination destination) {
		if (destination == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}
		if (destination.getId() == null) {
			throw new IllegalArgumentException("Destination ID cannot be null");
		}

		// Check if destination exists
		if (!destinationDAO.findById(destination.getId()).isPresent()) {
			throw new IllegalArgumentException("Destination not found with ID: " + destination.getId());
		}

		return destinationDAO.update(destination);
	}

	public void updateDescription(Long destinationId, String newDescription) {
		if (destinationId == null || destinationId <= 0) {
			throw new IllegalArgumentException("Invalid destination ID");
		}
		destinationDAO.updateDescription(destinationId, newDescription);
	}


	// DELETE
	public boolean deleteDestination(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid destination ID");
		}
		return destinationDAO.delete(id);
	}

	// UTILITY
	public List<Destination> getPopularDestinations(int limit) {
		if (limit <= 0) {
			throw new IllegalArgumentException("Limit must be positive");
		}
		return destinationDAO.getPopularDestinations(limit);
	}

	public void close() {
		if (destinationDAO != null) {
			destinationDAO.close();
		}
	}
}