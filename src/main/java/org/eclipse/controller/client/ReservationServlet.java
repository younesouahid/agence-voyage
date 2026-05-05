package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.eclipse.model.CircuitReservation;
import org.eclipse.model.FlightReservation;
import org.eclipse.model.HotelReservation;
import org.eclipse.model.User;
import org.eclipse.services.CircuitReservationService;
import org.eclipse.services.FlightReservationService;
import org.eclipse.services.HotelReservationService;
import org.eclipse.services.UserService;

/**
 * Servlet implementation class ReservationServlet
 */
@WebServlet("/ReservationServlet")
public class ReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FlightReservationService flightReservationService = new FlightReservationService();
	private HotelReservationService hotelReservationService = new HotelReservationService();
	private CircuitReservationService circuitReservationService = new CircuitReservationService();
	private UserService userService = new UserService();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		User user = (User) request.getSession().getAttribute("user");
		User user2 = userService.getUserById(Long.parseLong("14")).get();
		List<FlightReservation> flightReservations = flightReservationService.getConfirmedReservationsByUser(user2);
		List<HotelReservation> hotelReservations = hotelReservationService.getConfirmedReservationsByUser(user2);
		List<CircuitReservation> circuitReservations = circuitReservationService.getConfirmedReservationsByUser(user2);
		request.setAttribute("flightReservations", flightReservations);
		request.setAttribute("hotelReservations", hotelReservations);
		request.setAttribute("circuitReservations", circuitReservations);
		request.getRequestDispatcher("/jsp/client/reservations.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
