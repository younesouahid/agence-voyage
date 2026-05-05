package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.eclipse.model.Destination;
import org.eclipse.model.Flight;
import org.eclipse.services.DestinationService;
import org.eclipse.services.FlightService;

/**
 * Servlet implementation class FlightDetailsServlet
 */
@WebServlet("/flight/details")
public class FlightDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FlightService flightService = new FlightService();
	private DestinationService destinationService = new DestinationService();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String flightIdParam = request.getParameter("id");
		Flight flight = flightService.findById(Long.parseLong(flightIdParam)).get();
		List<Destination> destinations = destinationService.getAllDestinations();
		request.setAttribute("flight", flight);
		request.setAttribute("destinations", destinations);
		request.getRequestDispatcher("/flight-details.jsp").forward(request, response);
	}
	
}
