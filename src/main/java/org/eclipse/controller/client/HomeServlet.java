package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.eclipse.model.Circuit;
import org.eclipse.model.Flight;
import org.eclipse.model.Hotel;
import org.eclipse.services.CircuitService;
import org.eclipse.services.FlightService;
import org.eclipse.services.HotelService;

/**
 * Servlet implementation class HomeServlet
 */
@WebServlet("/home-client")
public class HomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FlightService flightService = new FlightService();
	private HotelService hotelService = new HotelService();
	private CircuitService circuitService = new CircuitService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HomeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<Flight> flights = flightService.getAllFlights();
		List<Hotel> hotels = hotelService.getAllHotels();
		List<Circuit> circuits = circuitService.getAllCircuits();
		
		// Create a merged list of all items
		List<Object> mergedList = new ArrayList<>();
		mergedList.addAll(flights);
		mergedList.addAll(hotels);
		mergedList.addAll(circuits);
		
		// Shuffle the list randomly
		Collections.shuffle(mergedList);
		
		// Set as request attribute to use in JSP
		request.setAttribute("items", mergedList);
		request.getRequestDispatcher("/jsp/client/home.jsp").forward(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String offerType = request.getParameter("offerType");
		
		if ("flight".equals(offerType)) {
			String departureDestination = request.getParameter("departureDestination");
			String arrivalDestination = request.getParameter("arrivalDestination");
			LocalDate departureDate = LocalDate.parse(request.getParameter("departureDate"));
			LocalDate returnDate = LocalDate.parse(request.getParameter("returnDate"));
			LocalDateTime departureDateTime = departureDate.atStartOfDay();
			LocalDateTime returnDateTime = returnDate.atStartOfDay();
			List<Flight> flights = flightService.searchFlightsByRouteAndDates(departureDestination, arrivalDestination, departureDateTime, returnDateTime);
			request.setAttribute("flights", flights);
			request.getRequestDispatcher("/jsp/client/searchResults.jsp").forward(request, response);
		}
		else if ("hotel".equals(offerType)) {
			String city = request.getParameter("city");
			List<Hotel> hotels = hotelService.getHotelsByCity(city);
			request.setAttribute("hotels", hotels);
			request.getRequestDispatcher("/jsp/client/searchResults.jsp").forward(request, response);
		}
		
		else if ("circuit".equals(offerType)) {
			String country = request.getParameter("country");
			List<Circuit> circuits = circuitService.getCircuitsByCountry(country);
			request.setAttribute("circuits", circuits);
			request.getRequestDispatcher("/jsp/client/searchResults.jsp").forward(request, response);
		}
		
	}

}