package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.eclipse.enums.PaymentStatus;
import org.eclipse.enums.ReservationStatus;
import org.eclipse.model.FlightPayment;
import org.eclipse.model.Hotel;
import org.eclipse.model.HotelPayment;
import org.eclipse.model.HotelReservation;
import org.eclipse.model.HotelTicket;
import org.eclipse.model.User;
import org.eclipse.services.HotelPaymentService;
import org.eclipse.services.HotelReservationService;
import org.eclipse.services.HotelService;
import org.eclipse.services.HotelTicketService;
import org.eclipse.services.UserService;

/**
 * Servlet implementation class HotelReservationServlet
 */
@WebServlet("/HotelReservationServlet")
public class HotelReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private HotelReservationService hotelReservationService = new HotelReservationService();
	private HotelService hotelService = new HotelService();
	private HotelTicketService hotelTicketService = new HotelTicketService();
	private UserService userService = new UserService();
	private HotelPaymentService hotelPaymentService = new HotelPaymentService();
	   
	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public HotelReservationServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		User user = (User) request.getSession().getAttribute("user");
		List<HotelReservation> reservations = hotelReservationService.getConfirmedReservationsByUser(user);
		request.setAttribute("reservations", reservations);
		request.getRequestDispatcher("/hotel-reservations.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String method = request.getParameter("_method");
		if("DELETE".equalsIgnoreCase(method)) {
			doDelete(request, response);
		} else if("PUT".equalsIgnoreCase(method)) {
			doPut(request, response);
		}
		else {
			User user = (User) request.getSession().getAttribute("user");
			String hotelParam = request.getParameter("hotelId");
			Long hotelId = Long.parseLong(hotelParam);
			Hotel hotel  = hotelService.findById(hotelId).get();
			
			// Use default dates if not provided
			LocalDate checkInDate = LocalDate.now();
			LocalDate checkOutDate = LocalDate.now().plusDays(1);
			
			// Try to get dates from request if available
			String checkInParam = request.getParameter("checkInDate");
			String checkOutParam = request.getParameter("checkOutDate");
			if (checkInParam != null && !checkInParam.isEmpty()) {
				checkInDate = LocalDate.parse(checkInParam);
			}
			if (checkOutParam != null && !checkOutParam.isEmpty()) {
				checkOutDate = LocalDate.parse(checkOutParam);
			}
			
			User user2 = userService.getUserById(Long.parseLong("14")).get();
			
			HotelReservation reservation = new HotelReservation(user2, hotel,  checkInDate, checkOutDate);
			hotelReservationService.createReservation(reservation);
			
			BigDecimal price = hotel.getPricePerNight();
			HotelPayment hotelPayment = new HotelPayment(reservation, price, PaymentStatus.COMPLETED);
			hotelPaymentService.createPayment(hotelPayment);
			
			String reserverFirstName = request.getParameter("passengerFirstName");
			String reserverLastName = request.getParameter("passengerLastName");
			String reserverEmail = request.getParameter("passengerEmail");
			String reserverPhone = request.getParameter("passengerPhoneNumber");
			HotelTicket ticket = new HotelTicket(reservation, reserverFirstName, reserverLastName, reserverPhone, reserverEmail);
			hotelTicketService.createHotelTicket(ticket);
		}
		
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String reservationIdParam = request.getParameter("reservationId");
		Long reservationId = Long.parseLong(reservationIdParam);
		HotelReservation reservation = hotelReservationService.findById(reservationId).get();
		String checkInDateParam = request.getParameter("checkInDate");
		String checkOutDateParam = request.getParameter("checkOutDate");
		LocalDate checkInDate = LocalDate.parse(checkInDateParam);
		LocalDate checkOutDate = LocalDate.parse(checkOutDateParam);
		int numberOfRooms = Integer.parseInt(request.getParameter("numberOfRooms"));
		BigDecimal pricePerNight = reservation.getHotel().getPricePerNight();
		BigDecimal total = pricePerNight.multiply(new BigDecimal(ChronoUnit.DAYS.between(checkInDate, checkOutDate)));
		BigDecimal totalAmount = total.multiply(new BigDecimal(numberOfRooms));
		reservation.setCheckInDate(checkInDate);
		reservation.setCheckOutDate(checkOutDate);
		hotelReservationService.updateReservation(reservation);
		doGet(request, response);
		
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String reservationIdParam = request.getParameter("id");
		Long reservationId = Long.parseLong(reservationIdParam);
		HotelReservation reservation = hotelReservationService.findById(reservationId).get();
		reservation.setStatus(ReservationStatus.CANCELLED);
		hotelReservationService.updateReservation(reservation);
		doGet(request, response);
	}

}
