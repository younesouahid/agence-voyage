package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.eclipse.model.Circuit;
import org.eclipse.services.CircuitService;

/**
 * Servlet implementation class CircuitDetails
 */
@WebServlet("/CircuitDetails")
public class CircuitDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CircuitService circuitService = new CircuitService();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String circuitIdParam = request.getParameter("circuitId");
		Circuit circuit = circuitService.findById(Long.parseLong(circuitIdParam)).get();
		request.setAttribute("circuit", circuit);
		request.getRequestDispatcher("/jsp/client/circuitDetails.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
