package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class TravelerServlet
 */
@WebServlet("/traveler-servlet")
public class TravelerServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TravelerServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Check both 'type' and 'reservationType' parameters for backward compatibility
		String reservationType = request.getParameter("type");
		if (reservationType == null || reservationType.trim().isEmpty()) {
			reservationType = request.getParameter("reservationType");
		}
		String offerIdParam = request.getParameter("offerId");
		
		// Validate parameters
		if (reservationType == null || reservationType.trim().isEmpty()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, 
				"Missing required parameter: type or reservationType");
			return;
		}
		
		if (offerIdParam == null || offerIdParam.trim().isEmpty()) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, 
				"Missing required parameter: offerId");
			return;
		}
		
		try {
			Long offerId = Long.parseLong(offerIdParam);
			request.setAttribute("offerId", offerId);
			request.setAttribute("reservationType", reservationType);
			request.getRequestDispatcher("/jsp/client/travellerDetails.jsp").forward(request, response);
		} catch (NumberFormatException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, 
				"Invalid offer ID format: " + offerIdParam);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
