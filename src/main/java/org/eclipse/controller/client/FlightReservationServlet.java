package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import org.eclipse.model.FlightReservation;
import org.eclipse.model.FlightTicket;
import org.eclipse.model.User;
import org.eclipse.enums.PaymentStatus;
import org.eclipse.enums.ReservationStatus;
import org.eclipse.enums.Role;
import org.eclipse.model.CircuitPayment;
import org.eclipse.model.Flight;
import org.eclipse.model.FlightPayment;
import org.eclipse.services.FlightPaymentService;
import org.eclipse.services.FlightReservationService;
import org.eclipse.services.FlightService;
import org.eclipse.services.FlightTicketService;
import org.eclipse.services.UserService;

/**
 * Servlet implementation class FlightReservationServlet
 */
@WebServlet("/FlightReservationServlet")
public class FlightReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FlightReservationService flightReservationService = new FlightReservationService();
	private FlightService flightService = new FlightService();
	private FlightTicketService flightTicket = new FlightTicketService();
	private FlightPaymentService flightPaymentServlet = new FlightPaymentService();
	private UserService userService = new UserService();
	private FlightPaymentService flightPaymentService = new FlightPaymentService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FlightReservationServlet() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		User user = (User) request.getSession().getAttribute("user");
		List<FlightReservation> reservations = flightReservationService.getConfirmedReservationsByUser(user);
		request.setAttribute("reservations", reservations);
		request.getRequestDispatcher("/jsp/client/reservations.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String method = request.getParameter("_method");
		if("DELETE".equalsIgnoreCase(method)) {
			doDelete(request, response);
		}
		else if("PUT".equalsIgnoreCase(method)) {
			doPut(request, response);
		}
		
		else {
			User user = (User) request.getSession().getAttribute("user");
			Long flightId = Long.parseLong(request.getParameter("flightId"));
		    Flight flight = flightService.findById(flightId).get();
		    
		    User user2 = userService.getUserById(Long.parseLong("14")).get();
		    
		    
		    // Create and save the reservation first
		    FlightReservation reservation = new FlightReservation(user2, flight);
		    FlightReservation savedReservation = flightReservationService.createReservation(reservation);
		    
		    BigDecimal price = flight.getPrice();
			FlightPayment flightPayment = new FlightPayment(reservation, price, PaymentStatus.COMPLETED);
			flightPaymentService.createPayment(flightPayment);
		    
		    
		    
		    // Get passenger details from request
		    String passangerFirstName = request.getParameter("passengerFirstName");
		    String passangerLastName = request.getParameter("passengerLastName");
		    String passangerPhoneNumber = request.getParameter("passengerPhoneNumber");
		    String passangerEmail = request.getParameter("passengerEmail");
		    
		    
		    
		    // Create ticket with the saved reservation (which now has an ID)
		    FlightTicket ticket = new FlightTicket(savedReservation, passangerFirstName, passangerLastName, passangerPhoneNumber, passangerEmail);
		    flightTicket.createFlightTicket(ticket);
		}
		
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String reservationIdParam = request.getParameter("id");
		Long reservationId = Long.parseLong(reservationIdParam);
		String numberOfPassengersParam = request.getParameter("numberOfPassengers");
		int numberOfPassengers = Integer.parseInt(numberOfPassengersParam);
		FlightReservation reservation = flightReservationService.findById(reservationId).get();
		flightReservationService.updateReservation(reservation);		
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String reservationIdParam = request.getParameter("id");
		Long reservationId = Long.parseLong(reservationIdParam);
		FlightReservation reservation = flightReservationService.findById(reservationId).get();
		reservation.setStatus(ReservationStatus.CANCELLED);
		flightReservationService.updateReservation(reservation);
		doGet(request, response);
	}

}
