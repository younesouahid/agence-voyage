package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.eclipse.model.Circuit;
import org.eclipse.services.CircuitService;

/**
 * Servlet implementation class CircuitDetailsServlet
 */
@WebServlet("/CircuitDetailsServlet")
public class CircuitDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CircuitService circuitService = new CircuitService();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String circuitIdParam = request.getParameter("id");
		Long circuitId = Long.parseLong(circuitIdParam);
		Circuit circuit = circuitService.findById(circuitId).get();
		request.setAttribute("circuit", circuit);
		request.getRequestDispatcher("/circuit-details.jsp").forward(request, response);
	}

}
