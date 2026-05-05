package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.eclipse.model.Destination;

import org.eclipse.services.DestinationService;

/**
 * Servlet implementation class DestinationDetailsServlet
 */
@WebServlet("/destination/details")
public class DestinationDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private DestinationService destinationService = new DestinationService();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String destinationIdParam = request.getParameter("id");
		Long destinationId = Long.parseLong(destinationIdParam);
		
		if(destinationId != null) {
			Destination destination = destinationService.findById(destinationId).get();
			request.setAttribute("destination", destination);
		}
		else {
			request.setAttribute("destination", null);
		}
		
		request.getRequestDispatcher("/destination-details.jsp").forward(request, response);

	}

}
