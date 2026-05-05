package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import org.eclipse.enums.PaymentStatus;
import org.eclipse.enums.ReservationStatus;
import org.eclipse.model.Circuit;
import org.eclipse.model.CircuitPayment;
import org.eclipse.model.CircuitReservation;
import org.eclipse.model.CircuitTicket;
import org.eclipse.model.HotelTicket;
import org.eclipse.model.User;
import org.eclipse.services.CircuitPaymentService;
import org.eclipse.services.CircuitReservationService;
import org.eclipse.services.CircuitService;
import org.eclipse.services.CircuitTicketService;
import org.eclipse.services.HotelTicketService;
import org.eclipse.services.UserService;

/**
 * Servlet implementation class CircuitReservationServlet
 */
@WebServlet("/CircuitReservationServlet")
public class CircuitReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CircuitReservationService circuitReservationService;
	private CircuitService circuitService;
	private CircuitTicketService circuitTicketService;
	private CircuitPaymentService circuitPaymentService;
	private UserService userService;
	   
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CircuitReservationServlet() {
		super();
		this.circuitReservationService = new CircuitReservationService();
		this.circuitService = new CircuitService();
		this.circuitTicketService = new CircuitTicketService();
		this.circuitPaymentService = new CircuitPaymentService();
		this.userService = new UserService();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		User user = (User) request.getSession().getAttribute("user");
		List<CircuitReservation> reservations = circuitReservationService.getConfirmedReservationsByUser(user);
		request.setAttribute("reservations", reservations);
		request.getRequestDispatcher("/WEB-INF/views/circuitReservations.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String method = request.getParameter("_method");
		if("DELETE".equalsIgnoreCase(method)) {
			doDelete(request, response);
		} else if("PUT".equalsIgnoreCase(method)) {
			doPut(request, response);
		}
		else {
			// Validate circuitId parameter
			String circuitIdParam = request.getParameter("circuitId");
			if (circuitIdParam == null || circuitIdParam.trim().isEmpty()) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST, 
					"Missing required parameter: circuitId. Please select a package to continue.");
				return;
			}
			
			try {
				User user = (User) request.getSession().getAttribute("user");
				
				
				User user2 = userService.getUserById(Long.parseLong("2")).get();
				Long circuitId = Long.parseLong(circuitIdParam);
				Circuit circuit = circuitService.findById(circuitId).orElse(null);
				
				if (circuit == null) {
					response.sendError(HttpServletResponse.SC_NOT_FOUND, 
						"Package not found with ID: " + circuitId);
					return;
				}
			
				CircuitReservation reservation = new CircuitReservation(user2, circuit);
				circuitReservationService.createReservation(reservation);
				
				BigDecimal price = circuit.getPrice();
				CircuitPayment circuitPayment = new CircuitPayment(reservation, price, PaymentStatus.COMPLETED);
				circuitPaymentService.createPayment(circuitPayment);
				
				String passangerFirstName = request.getParameter("passengerFirstName");
				String passangerLastName = request.getParameter("passengerLastName");
				String passangerPhoneNumber = request.getParameter("passengerPhoneNumber");
				String passangerEmail = request.getParameter("passengerEmail");
				CircuitTicket circuitTicket = new CircuitTicket(reservation, passangerFirstName, passangerLastName, passangerPhoneNumber, passangerEmail);
				
				circuitTicketService.createCircuitTicket(circuitTicket);
				
			} catch (NumberFormatException e) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST, 
					"Invalid circuit ID format: " + circuitIdParam);
				return;
			}
		}
		
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String idParam = request.getParameter("reservationId");
		Long reservationId = Long.parseLong(idParam);
		CircuitReservation reservation = circuitReservationService.findById(reservationId).get();
		String numberOfTravelersParam = request.getParameter("numberOfTravelers");
		int numberOfTravelers = Integer.parseInt(numberOfTravelersParam);
		BigDecimal price = reservation.getCircuit().getPrice();
		BigDecimal totalAmount = price.multiply(BigDecimal.valueOf(numberOfTravelers));
		circuitReservationService.updateReservation(reservation);
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String idParam = request.getParameter("reservationId");
		Long reservationId = Long.parseLong(idParam);
		CircuitReservation reservation = circuitReservationService.findById(reservationId).get();
		reservation.setStatus(ReservationStatus.CANCELLED);
		circuitReservationService.updateReservation(reservation);
		doGet(request, response);
	}

}
