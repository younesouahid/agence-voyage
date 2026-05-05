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

public class FlightService {

	private FlightDAO flightDAO;

	public FlightService() {
		this.flightDAO = new FlightDAO();
	}

	public FlightService(FlightDAO flightDAO) {
		this.flightDAO = flightDAO;
	}

	// CREATE
	public Flight createFlight(Destination departureDestination, Destination arrivalDestination,
			LocalDateTime departureDate, LocalDateTime returnDate, BigDecimal price, Integer availableSeats, String imageUrl) {

		// Validate inputs
		if (departureDestination == null || arrivalDestination == null) {
			throw new IllegalArgumentException("Departure and arrival destinations cannot be null");
		}
		if (departureDestination.equals(arrivalDestination)) {
			throw new IllegalArgumentException("Departure and arrival destinations must be different");
		}
		if (departureDate == null) {
			throw new IllegalArgumentException("Departure date cannot be null");
		}
		if (departureDate.isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("Departure date cannot be in the past");
		}
		if (returnDate != null && returnDate.isBefore(departureDate)) {
			throw new IllegalArgumentException("Return date must be after departure date");
		}
		if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Price must be greater than zero");
		}
		if (availableSeats == null || availableSeats < 0) {
			throw new IllegalArgumentException("Available seats cannot be negative");
		}

		Flight flight = new Flight(departureDestination, arrivalDestination, departureDate, 
				returnDate, price, availableSeats, imageUrl);
		return flightDAO.save(flight);
	}

	public Flight createFlight(Flight flight) {
		if (flight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		return flightDAO.save(flight);
	}

	// READ
	public Optional<Flight> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid flight ID");
		}
		return flightDAO.findById(id);
	}

	public List<Flight> getAllFlights() {
		return flightDAO.findAll();
	}

	public List<Flight> searchFlights(Destination departure, Destination arrival) {
		if (departure == null || arrival == null) {
			throw new IllegalArgumentException("Departure and arrival destinations cannot be null");
		}
		return flightDAO.findByRoute(departure, arrival);
	}

	public List<Flight> searchFlightsByRouteAndDepartureDate(String departure, String arrival, 
			LocalDateTime departureDate) {
		if (departure == null || arrival == null) {
			throw new IllegalArgumentException("Departure and arrival destinations cannot be null");
		}
		if (departureDate == null) {
			throw new IllegalArgumentException("Departure date cannot be null");
		}
		return flightDAO.findByRouteAndDepartureDate(departure, arrival, departureDate);
	}

	public List<Flight> searchFlightsByRouteAndDates(String departure, String arrival, 
			LocalDateTime departureDate, LocalDateTime returnDate) {
		if (departure == null || arrival == null) {
			throw new IllegalArgumentException("Departure and arrival destinations cannot be null");
		}
		if (departureDate == null) {
			throw new IllegalArgumentException("Departure date cannot be null");
		}
		if (returnDate != null && returnDate.isBefore(departureDate)) {
			throw new IllegalArgumentException("Return date must be after departure date");
		}
		return flightDAO.findByRouteAndDates(departure, arrival, departureDate, returnDate);
	}

	public List<Flight> getFlightsByDeparture(Destination destination) {
		if (destination == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}
		return flightDAO.findByDepartureDestination(destination);
	}

	public List<Flight> getFlightsByArrival(Destination destination) {
		if (destination == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}
		return flightDAO.findByArrivalDestination(destination);
	}

	public List<Flight> getFlightsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
		if (startDate == null || endDate == null) {
			throw new IllegalArgumentException("Start and end dates cannot be null");
		}
		if (endDate.isBefore(startDate)) {
			throw new IllegalArgumentException("End date must be after start date");
		}
		return flightDAO.findByDateRange(startDate, endDate);
	}

	public List<Flight> getAvailableFlights(int minSeats) {
		if (minSeats < 0) {
			throw new IllegalArgumentException("Minimum seats cannot be negative");
		}
		return flightDAO.findAvailableFlights(minSeats);
	}

	public List<Flight> getFlightsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
		if (minPrice == null || maxPrice == null) {
			throw new IllegalArgumentException("Price range cannot be null");
		}
		if (maxPrice.compareTo(minPrice) < 0) {
			throw new IllegalArgumentException("Max price must be greater than min price");
		}
		return flightDAO.findByPriceRange(minPrice, maxPrice);
	}

	public long getTotalFlights() {
		return flightDAO.count();
	}

	// UPDATE
	public Flight updateFlight(Flight flight) {
		if (flight == null) {
			throw new IllegalArgumentException("Flight cannot be null");
		}
		if (flight.getId() == null) {
			throw new IllegalArgumentException("Flight ID cannot be null");
		}

		// Check if flight exists
		if (!flightDAO.findById(flight.getId()).isPresent()) {
			throw new IllegalArgumentException("Flight not found with ID: " + flight.getId());
		}

		return flightDAO.update(flight);
	}

	public void updateAvailableSeats(Long flightId, int newSeats) {
		if (flightId == null || flightId <= 0) {
			throw new IllegalArgumentException("Invalid flight ID");
		}
		if (newSeats < 0) {
			throw new IllegalArgumentException("Available seats cannot be negative");
		}
		flightDAO.updateAvailableSeats(flightId, newSeats);
	}

	public boolean bookSeats(Long flightId, int seatsToBook) {
		if (flightId == null || flightId <= 0) {
			throw new IllegalArgumentException("Invalid flight ID");
		}
		if (seatsToBook <= 0) {
			throw new IllegalArgumentException("Seats to book must be positive");
		}

		Optional<Flight> flightOpt = flightDAO.findById(flightId);
		if (!flightOpt.isPresent()) {
			throw new IllegalArgumentException("Flight not found");
		}

		Flight flight = flightOpt.get();
		if (flight.getAvailableSeats() < seatsToBook) {
			return false; // Not enough seats
		}

		int newSeats = flight.getAvailableSeats() - seatsToBook;
		flightDAO.updateAvailableSeats(flightId, newSeats);
		return true;
	}

	// DELETE
	public boolean deleteFlight(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid flight ID");
		}
		return flightDAO.delete(id);
	}

	// UTILITY
	public void close() {
		if (flightDAO != null) {
			flightDAO.close();
		}
	}
}
