package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import org.eclipse.enums.Role;
import org.eclipse.model.*;
import org.eclipse.services.*;

/**
 * Servlet implementation class DashboardHomeServlet
 * Handles admin dashboard data aggregation and display
 */
@WebServlet("/admdashboard")
public class DashboardHomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	// Services
	private UserService userService;
	private FlightService flightService;
	private HotelService hotelService;
	private CircuitService circuitService;
	private FlightReservationService flightReservationService;
	private HotelReservationService hotelReservationService;
	private CircuitReservationService circuitReservationService;
	private FlightPaymentService flightPaymentService;
	private HotelPaymentService hotelPaymentService;
	private CircuitPaymentService circuitPaymentService;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DashboardHomeServlet() {
        super();
        initializeServices();
    }
    
    /**
     * Initialize all services
     */
    private void initializeServices() {
    	userService = new UserService();
    	flightService = new FlightService();
    	hotelService = new HotelService();
    	circuitService = new CircuitService();
    	flightReservationService = new FlightReservationService();
    	hotelReservationService = new HotelReservationService();
    	circuitReservationService = new CircuitReservationService();
    	flightPaymentService = new FlightPaymentService();
    	hotelPaymentService = new HotelPaymentService();
    	circuitPaymentService = new CircuitPaymentService();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			// === USER STATISTICS ===
			long totalUsers = userService.getTotalUserCount();
			long totalClients = userService.getUserCountByRole(Role.CLIENT);
			long totalStaff = userService.getUserCountByRole(Role.ADMIN);
			
			// === INVENTORY STATISTICS ===
			List<Flight> allFlights = flightService.getAllFlights();
			List<Hotel> allHotels = hotelService.getAllHotels();
			List<Circuit> allCircuits = circuitService.getAllCircuits();
			
			int totalFlights = allFlights.size();
			int totalHotels = allHotels.size();
			int totalCircuits = allCircuits.size();
			int totalServices = totalFlights + totalHotels + totalCircuits;
			
			// === RESERVATION STATISTICS ===
			List<FlightReservation> flightReservations = flightReservationService.getAllReservations();
			List<HotelReservation> hotelReservations = hotelReservationService.getAllReservations();
			List<CircuitReservation> circuitReservations = circuitReservationService.getAllReservations();
			
			int totalFlightBookings = flightReservations.size();
			int totalHotelBookings = hotelReservations.size();
			int totalCircuitBookings = circuitReservations.size();
			int totalBookings = totalFlightBookings + totalHotelBookings + totalCircuitBookings;
			
			// === PAYMENT/REVENUE STATISTICS ===
			List<FlightPayment> flightPayments = flightPaymentService.getAllPayments();
			List<HotelPayment> hotelPayments = hotelPaymentService.getAllPayments();
			List<CircuitPayment> circuitPayments = circuitPaymentService.getAllPayments();
			
			// Calculate total revenue
			BigDecimal totalRevenue = BigDecimal.ZERO;
			
			for (FlightPayment payment : flightPayments) {
				totalRevenue = totalRevenue.add(payment.getAmount());
			}
			for (HotelPayment payment : hotelPayments) {
				totalRevenue = totalRevenue.add(payment.getAmount());
			}
			for (CircuitPayment payment : circuitPayments) {
				totalRevenue = totalRevenue.add(payment.getAmount());
			}
			
			// === SET REQUEST ATTRIBUTES ===
			
			// User stats
			request.setAttribute("totalUsers", totalUsers);
			request.setAttribute("totalClients", totalClients);
			request.setAttribute("totalStaff", totalStaff);
			
			// Service stats
			request.setAttribute("totalServices", totalServices);
			request.setAttribute("totalFlights", totalFlights);
			request.setAttribute("totalHotels", totalHotels);
			request.setAttribute("totalCircuits", totalCircuits);
			
			// Booking stats
			request.setAttribute("totalBookings", totalBookings);
			request.setAttribute("totalFlightBookings", totalFlightBookings);
			request.setAttribute("totalHotelBookings", totalHotelBookings);
			request.setAttribute("totalCircuitBookings", totalCircuitBookings);
			
			// Revenue stats
			request.setAttribute("totalRevenue", totalRevenue);
			
			// Lists for detailed views
			request.setAttribute("flightReservations", flightReservations);
			request.setAttribute("hotelReservations", hotelReservations);
			request.setAttribute("circuitReservations", circuitReservations);
			
			request.setAttribute("allFlights", allFlights);
			request.setAttribute("allHotels", allHotels);
			request.setAttribute("allCircuits", allCircuits);
			
			// Forward to JSP
			request.getRequestDispatcher("/jsp/admin/home.jsp").forward(request, response);
			
		} catch (Exception e) {
			e.printStackTrace();
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, 
					"Error loading dashboard data: " + e.getMessage());
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
