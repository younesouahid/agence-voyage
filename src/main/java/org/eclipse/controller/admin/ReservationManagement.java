package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;

import org.eclipse.model.CircuitReservation;
import org.eclipse.model.Flight;
import org.eclipse.model.FlightReservation;
import org.eclipse.model.HotelReservation;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.eclipse.services.CircuitReservationService;
import org.eclipse.services.FlightReservationService;
import org.eclipse.services.HotelReservationService;

/**
 * Servlet implementation class ReservationManagement
 */
@WebServlet("/ReservationManagement")
public class ReservationManagement extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FlightReservationService reservationService = new FlightReservationService();
	private HotelReservationService hotelReservationService = new HotelReservationService();
	private CircuitReservationService circuitReservationService = new CircuitReservationService();
	   
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ReservationManagement() {
		super();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<FlightReservation> flightReservations = reservationService.getAllReservations();
		List<HotelReservation> hotelReservations = hotelReservationService.getAllReservations();
		List<CircuitReservation> circuitReservations = circuitReservationService.getAllReservations();
		request.setAttribute("flightReservations", flightReservations);
		request.setAttribute("hotelReservations", hotelReservations);
		request.setAttribute("circuitReservations", circuitReservations);
		request.getRequestDispatcher("/jsp/admin/reservations.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doDelete(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String idParam = request.getParameter("id");
		String typeParam = request.getParameter("type");
		Long id = Long.parseLong(idParam);
		if("flight".equalsIgnoreCase(typeParam)) {
			reservationService.deleteReservation(id);
		} else if("hotel".equalsIgnoreCase(typeParam)) {
			hotelReservationService.deleteReservation(id);
		} else if("circuit".equalsIgnoreCase(typeParam)) {
			circuitReservationService.deleteReservation(id);
		}
		doGet(request, response);
	}

}
