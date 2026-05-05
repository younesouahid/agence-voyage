package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.eclipse.model.Destination;
import org.eclipse.services.DestinationService;

/**
 * Servlet implementation class DestinationManagementServlet
 */
@WebServlet("/destination-management")
public class DestinationManagementServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private DestinationService destinationService = new DestinationService();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<Destination> destinations = destinationService.getAllDestinations();
		request.setAttribute("destinations", destinations);
		request.getRequestDispatcher("/jsp/admin/destinations.jsp").forward(request, response);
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
			String country = request.getParameter("country");
			String city = request.getParameter("city");
			String description = request.getParameter("description");
			Destination destination = new Destination(country, city, description);
			destinationService.createDestination(destination);
		}
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String destinationIdParam = request.getParameter("id");
		Long destinationId = Long.parseLong(destinationIdParam);
		String country = request.getParameter("country");
		String city = request.getParameter("city");
		String description = request.getParameter("description");
		
		Destination destination = destinationService.findById(destinationId).get();
		destination.setCountry(country);
		destination.setCity(city);
		destination.setDescription(description);
		destinationService.updateDestination(destination);
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String destinationIdParam = request.getParameter("id");
		if(destinationIdParam != null || !destinationIdParam.isEmpty()) {
			Long destinationId = Long.parseLong(destinationIdParam);
			destinationService.deleteDestination(destinationId);
		}
		
		doGet(request, response);
	}

}
