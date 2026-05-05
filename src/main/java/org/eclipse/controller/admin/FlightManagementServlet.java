package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;

import org.eclipse.model.Destination;
import org.eclipse.model.Flight;
import org.eclipse.services.DestinationService;
import org.eclipse.services.FlightService;

/**
 * Servlet implementation class FlightManagementServlet
 */
@WebServlet("/flight-management")
@MultipartConfig(
	fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
	maxFileSize = 1024 * 1024 * 10,       // 10MB
	maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class FlightManagementServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private FlightService flightService = new FlightService();
	private DestinationService destinationService = new DestinationService();
	private static final String UPLOAD_DIR = "uploads/flights";
	
	/**
	 * Helper method to handle file upload
	 */
	private String handleFileUpload(HttpServletRequest request) throws IOException, ServletException {
		Part filePart = request.getPart("imageFile");
		
		if (filePart != null && filePart.getSize() > 0) {
			String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
			
			// Generate unique filename to avoid conflicts
			String timestamp = String.valueOf(System.currentTimeMillis());
			String extension = fileName.substring(fileName.lastIndexOf("."));
			String uniqueFileName = "flight_" + timestamp + extension;
			
			// Get the real path to the webapp directory
			String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;
			
			// Create directory if it doesn't exist
			File uploadDir = new File(uploadPath);
			if (!uploadDir.exists()) {
				uploadDir.mkdirs();
			}
			
			// Save the file
			Path filePath = Paths.get(uploadPath, uniqueFileName);
			try (InputStream fileContent = filePart.getInputStream()) {
				Files.copy(fileContent, filePath, StandardCopyOption.REPLACE_EXISTING);
			}
			
			// Return the relative URL path
			return UPLOAD_DIR + "/" + uniqueFileName;
		}
		
		return null;
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<Flight> flights = flightService.getAllFlights();
		List<Destination> destinations = destinationService.getAllDestinations();
		request.setAttribute("flights", flights);
		request.setAttribute("destinations", destinations);
		request.getRequestDispatcher("/jsp/admin/flightOffers.jsp").forward(request, response);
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
			
			Destination departure = destinationService.findById(Long.parseLong(request.getParameter("departureId"))).get();
			Destination arrival = destinationService.findById(Long.parseLong(request.getParameter("arrivalId"))).get();
			LocalDateTime departureTime = LocalDateTime.parse(request.getParameter("departureTime"));
			LocalDateTime arrivalTime = LocalDateTime.parse(request.getParameter("arrivalTime"));
			String priceParam = request.getParameter("price");
			BigDecimal price = new BigDecimal(priceParam);
			int availableSeats = Integer.parseInt(request.getParameter("availableSeats"));
			
			// Handle file upload
			String imageUrl = handleFileUpload(request);
			if (imageUrl == null) {
				// If no file uploaded, check for existing image URL
				imageUrl = request.getParameter("existingImageUrl");
			}
			
			Flight flight = new Flight(departure, arrival, departureTime, arrivalTime, price, availableSeats, imageUrl);
			flightService.createFlight(flight);
		}
		
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String flightIdParam = request.getParameter("id");
		Destination departure = destinationService.findById(Long.parseLong(request.getParameter("departureId"))).get();
		Destination arrival = destinationService.findById(Long.parseLong(request.getParameter("arrivalId"))).get();
		LocalDateTime departureTime = LocalDateTime.parse(request.getParameter("departureTime"));
		LocalDateTime arrivalTime = LocalDateTime.parse(request.getParameter("arrivalTime"));
		String priceParam = request.getParameter("price");
		BigDecimal price = new BigDecimal(priceParam);
		int availableSeats = Integer.parseInt(request.getParameter("availableSeats"));
		
		// Handle file upload
		String imageUrl = handleFileUpload(request);
		if (imageUrl == null) {
			// If no new file uploaded, use existing image URL
			imageUrl = request.getParameter("existingImageUrl");
		}
		
		Flight flight = flightService.findById(Long.parseLong(flightIdParam)).get();
		flight.setDepartureDestination(departure);
		flight.setArrivalDestination(arrival);
		flight.setDepartureDate(departureTime);
		flight.setReturnDate(arrivalTime);
		flight.setPrice(price);
		flight.setAvailableSeats(availableSeats);
		flight.setImageUrl(imageUrl);
		flightService.updateFlight(flight);
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String flightIdParam = request.getParameter("id");
		Long flightId = Long.parseLong(flightIdParam);
		flightService.deleteFlight(flightId);
		doGet(request, response);
	}

}
