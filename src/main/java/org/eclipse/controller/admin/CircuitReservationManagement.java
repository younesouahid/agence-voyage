package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.eclipse.model.CircuitReservation;
import org.eclipse.services.CircuitReservationService;

/**
 * Servlet implementation class CircuitReservationManagement
 */
@WebServlet("/CircuitReservationManagement")
public class CircuitReservationManagement extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CircuitReservationService reservationService = new CircuitReservationService();
	   
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CircuitReservationManagement() {
		super();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<CircuitReservation> reservations = reservationService.getAllReservations();
		request.setAttribute("reservations", reservations);
		request.getRequestDispatcher("/admin/circuitReservations.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String method = request.getParameter("_method");
		if ("DELETE".equalsIgnoreCase(method)) {
			doDelete(request, response);
		}
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String idParam = request.getParameter("id");
		Long id = Long.parseLong(idParam);
		reservationService.deleteReservation(id);
		doGet(request, response);
	}

}
