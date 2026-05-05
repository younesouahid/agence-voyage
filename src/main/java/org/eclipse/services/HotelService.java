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

public class HotelService {

	private HotelDAO hotelDAO;

	public HotelService() {
		this.hotelDAO = new HotelDAO();
	}

	public HotelService(HotelDAO hotelDAO) {
		this.hotelDAO = hotelDAO;
	}

	// CREATE
	public Hotel createHotel(String name, Destination destination, BigDecimal pricePerNight, 
			Integer availableRooms, String description, String imageUrl) {

		// Validate inputs
		if (name == null || name.trim().isEmpty()) {
			throw new IllegalArgumentException("Hotel name cannot be empty");
		}
		if (destination == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}
		if (pricePerNight == null || pricePerNight.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Price per night must be greater than zero");
		}
		if (availableRooms == null || availableRooms < 0) {
			throw new IllegalArgumentException("Available rooms cannot be negative");
		}

		Hotel hotel = new Hotel(name, destination, pricePerNight, availableRooms, description, imageUrl);
		return hotelDAO.save(hotel);
	}

	public Hotel createHotel(Hotel hotel) {
		if (hotel == null) {
			throw new IllegalArgumentException("Hotel cannot be null");
		}
		return hotelDAO.save(hotel);
	}

	// READ
	public Optional<Hotel> findById(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid hotel ID");
		}
		return hotelDAO.findById(id);
	}

	public List<Hotel> getAllHotels() {
		return hotelDAO.findAll();
	}

	public List<Hotel> getHotelsByCity(String city) {
		if (city == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}
		return hotelDAO.findByCity(city);
	}

	public List<Hotel> searchHotels(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return getAllHotels();
		}
		return hotelDAO.search(keyword);
	}

	public List<Hotel> getHotelsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
		if (minPrice == null || maxPrice == null) {
			throw new IllegalArgumentException("Price range cannot be null");
		}
		if (maxPrice.compareTo(minPrice) < 0) {
			throw new IllegalArgumentException("Max price must be greater than min price");
		}
		return hotelDAO.findByPriceRange(minPrice, maxPrice);
	}

	public List<Hotel> getAvailableHotels(int minRooms) {
		if (minRooms < 0) {
			throw new IllegalArgumentException("Minimum rooms cannot be negative");
		}
		return hotelDAO.findAvailableHotels(minRooms);
	}

	public long getTotalHotels() {
		return hotelDAO.count();
	}

	public long getHotelCountByDestination(Destination destination) {
		if (destination == null) {
			throw new IllegalArgumentException("Destination cannot be null");
		}
		return hotelDAO.countByDestination(destination);
	}

	// UPDATE
	public Hotel updateHotel(Hotel hotel) {
		if (hotel == null) {
			throw new IllegalArgumentException("Hotel cannot be null");
		}
		if (hotel.getId() == null) {
			throw new IllegalArgumentException("Hotel ID cannot be null");
		}

		// Check if hotel exists
		if (!hotelDAO.findById(hotel.getId()).isPresent()) {
			throw new IllegalArgumentException("Hotel not found with ID: " + hotel.getId());
		}

		return hotelDAO.update(hotel);
	}

	public void updateAvailableRooms(Long hotelId, int newRooms) {
		if (hotelId == null || hotelId <= 0) {
			throw new IllegalArgumentException("Invalid hotel ID");
		}
		if (newRooms < 0) {
			throw new IllegalArgumentException("Available rooms cannot be negative");
		}
		hotelDAO.updateAvailableRooms(hotelId, newRooms);
	}

	public boolean bookRooms(Long hotelId, int roomsToBook) {
		if (hotelId == null || hotelId <= 0) {
			throw new IllegalArgumentException("Invalid hotel ID");
		}
		if (roomsToBook <= 0) {
			throw new IllegalArgumentException("Rooms to book must be positive");
		}

		Optional<Hotel> hotelOpt = hotelDAO.findById(hotelId);
		if (!hotelOpt.isPresent()) {
			throw new IllegalArgumentException("Hotel not found");
		}

		Hotel hotel = hotelOpt.get();
		if (hotel.getAvailableRooms() < roomsToBook) {
			return false; // Not enough rooms
		}

		int newRooms = hotel.getAvailableRooms() - roomsToBook;
		hotelDAO.updateAvailableRooms(hotelId, newRooms);
		return true;
	}

	// DELETE
	public boolean deleteHotel(Long id) {
		if (id == null || id <= 0) {
			throw new IllegalArgumentException("Invalid hotel ID");
		}
		return hotelDAO.delete(id);
	}

	// UTILITY
	public void close() {
		if (hotelDAO != null) {
			hotelDAO.close();
		}
	}
}