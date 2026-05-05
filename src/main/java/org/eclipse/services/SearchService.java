package org.eclipse.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.dao.CircuitDAO;
import org.eclipse.dao.DestinationDAO;
import org.eclipse.dao.FlightDAO;
import org.eclipse.dao.HotelDAO;
import org.eclipse.model.Circuit;
import org.eclipse.model.Destination;
import org.eclipse.model.Flight;
import org.eclipse.model.Hotel;

/**
 * Unified search service for the travel agency.
 * Provides centralized search functionality across all entities.
 */
public class SearchService {

    private final FlightDAO flightDAO;
    private final HotelDAO hotelDAO;
    private final CircuitDAO circuitDAO;
    private final DestinationDAO destinationDAO;

    public SearchService() {
        this.flightDAO = new FlightDAO();
        this.hotelDAO = new HotelDAO();
        this.circuitDAO = new CircuitDAO();
        this.destinationDAO = new DestinationDAO();
    }

    public SearchService(FlightDAO flightDAO, HotelDAO hotelDAO, 
                         CircuitDAO circuitDAO, DestinationDAO destinationDAO) {
        this.flightDAO = flightDAO;
        this.hotelDAO = hotelDAO;
        this.circuitDAO = circuitDAO;
        this.destinationDAO = destinationDAO;
    }

    // ==================== DESTINATION SEARCH ====================

    /**
     * Search destinations by keyword (name, country, or description)
     */
    public List<Destination> searchDestinations(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return destinationDAO.searchDestination(keyword);
    }

    // ==================== FLIGHT SEARCH ====================

    /**
     * Search flights by departure and arrival destinations
     */
    public List<Flight> searchFlights(Destination departure, Destination arrival) {
        if (departure == null || arrival == null) {
            return new ArrayList<>();
        }
        return flightDAO.findByRoute(departure, arrival);
    }

    /**
     * Search flights by destination name keyword
     */
    public List<Flight> searchFlightsByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String lowerKeyword = keyword.toLowerCase();
        return flightDAO.findAll().stream()
                .filter(f -> f.getDepartureDestination().getCity().toLowerCase().contains(lowerKeyword)
                        || f.getDepartureDestination().getCountry().toLowerCase().contains(lowerKeyword)
                        || f.getArrivalDestination().getCity().toLowerCase().contains(lowerKeyword)
                        || f.getArrivalDestination().getCountry().toLowerCase().contains(lowerKeyword))
                .toList();
    }

    /**
     * Search flights with filters
     */
    public List<Flight> searchFlights(Destination departure, Destination arrival,
                                       LocalDateTime departureDate, BigDecimal maxPrice) {
        List<Flight> results = searchFlights(departure, arrival);
        
        return results.stream()
                .filter(f -> departureDate == null || !f.getDepartureDate().isBefore(departureDate))
                .filter(f -> maxPrice == null || f.getPrice().compareTo(maxPrice) <= 0)
                .toList();
    }

    // ==================== HOTEL SEARCH ====================

    /**
     * Search hotels by keyword (name or description)
     */
    public List<Hotel> searchHotels(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return hotelDAO.search(keyword);
    }

    /**
     * Search hotels by destination
     */
    public List<Hotel> searchHotelsByDestination(String city) {
        if (city == null) {
            return new ArrayList<>();
        }
        return hotelDAO.findByCity(city);
    }

    /**
     * Search hotels with price filter
     */
    public List<Hotel> searchHotels(String keyword, BigDecimal maxPricePerNight) {
        List<Hotel> results = searchHotels(keyword);
        
        if (maxPricePerNight == null) {
            return results;
        }
        
        return results.stream()
                .filter(h -> h.getPricePerNight().compareTo(maxPricePerNight) <= 0)
                .toList();
    }

    // ==================== CIRCUIT SEARCH ====================

    /**
     * Search circuits by keyword
     */
    public List<Circuit> searchCircuits(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return circuitDAO.search(keyword);
    }

    /**
     * Search circuits with price filter
     */
    public List<Circuit> searchCircuits(String keyword, BigDecimal maxPrice) {
        List<Circuit> results = searchCircuits(keyword);
        
        if (maxPrice == null) {
            return results;
        }
        
        return results.stream()
                .filter(c -> c.getPrice().compareTo(maxPrice) <= 0)
                .toList();
    }

    // ==================== GLOBAL SEARCH ====================

    /**
     * Search results container for global search
     */
    public static class SearchResults {
        private List<Destination> destinations;
        private List<Flight> flights;
        private List<Hotel> hotels;
        private List<Circuit> circuits;

        public SearchResults() {
            this.destinations = new ArrayList<>();
            this.flights = new ArrayList<>();
            this.hotels = new ArrayList<>();
            this.circuits = new ArrayList<>();
        }

        // Getters and setters
        public List<Destination> getDestinations() { return destinations; }
        public void setDestinations(List<Destination> destinations) { this.destinations = destinations; }
        
        public List<Flight> getFlights() { return flights; }
        public void setFlights(List<Flight> flights) { this.flights = flights; }
        
        public List<Hotel> getHotels() { return hotels; }
        public void setHotels(List<Hotel> hotels) { this.hotels = hotels; }
        
        public List<Circuit> getCircuits() { return circuits; }
        public void setCircuits(List<Circuit> circuits) { this.circuits = circuits; }

        public boolean isEmpty() {
            return destinations.isEmpty() && flights.isEmpty() 
                    && hotels.isEmpty() && circuits.isEmpty();
        }

        public int getTotalResults() {
            return destinations.size() + flights.size() 
                    + hotels.size() + circuits.size();
        }
    }

    /**
     * Global search across all entities
     * Useful for a unified search bar in the UI
     */
    public SearchResults globalSearch(String keyword) {
        SearchResults results = new SearchResults();
        
        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }

        results.setDestinations(searchDestinations(keyword));
        results.setFlights(searchFlightsByKeyword(keyword));
        results.setHotels(searchHotels(keyword));
        results.setCircuits(searchCircuits(keyword));

        return results;
    }
}