package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.eclipse.model.Hotel;
import org.eclipse.services.HotelService;

/**
 * Servlet implementation class HotelDetailsServlet
 */
@WebServlet("/HotelDetailsServlet")
public class HotelDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private HotelService hotelService = new HotelService();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String hotelIdParam = request.getParameter("id");
		Long hotelId = Long.parseLong(hotelIdParam);
		Hotel hotel = hotelService.findById(hotelId).get();
		request.setAttribute("hotel", hotel);
		request.getRequestDispatcher("/hotel-details.jsp").forward(request, response);
	}

}
