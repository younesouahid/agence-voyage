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
import java.util.List;

import org.eclipse.model.Destination;
import org.eclipse.model.Hotel;
import org.eclipse.services.DestinationService;
import org.eclipse.services.HotelService;

/**
 * Servlet implementation class HotelManagementServlet
 */
@WebServlet("/hotel-management")
@MultipartConfig(
	fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
	maxFileSize = 1024 * 1024 * 10,       // 10MB
	maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class HotelManagementServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private HotelService hotelService = new HotelService();
	private DestinationService destinationService = new DestinationService();
	private static final String UPLOAD_DIR = "uploads/hotels";
	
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
			String uniqueFileName = "hotel_" + timestamp + extension;
			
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
		
		List<Hotel> hotels = hotelService.getAllHotels();
		List<Destination> destinations = destinationService.getAllDestinations();
		request.setAttribute("hotels", hotels);
		request.setAttribute("destinations", destinations);
		request.getRequestDispatcher("/jsp/admin/hotelOffer.jsp").forward(request, response);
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
			
			String name = request.getParameter("name");
			Destination destination = destinationService.findById(Long.parseLong(request.getParameter("destinationId"))).get();
			String priceParam = request.getParameter("pricePerNight");
			BigDecimal pricePerNight = new BigDecimal(priceParam);
			String availableRoomsParam = request.getParameter("availableRooms");
			int availableRooms = Integer.parseInt(availableRoomsParam);
			String description = request.getParameter("description");
			
			// Handle file upload
			String imageUrl = handleFileUpload(request);
			if (imageUrl == null) {
				// If no file uploaded, check for existing image URL
				imageUrl = request.getParameter("existingImageUrl");
			}
			
			Hotel hotel = new Hotel(name, destination, pricePerNight, availableRooms, description, imageUrl);
			hotelService.createHotel(hotel);
		}
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String hotelIdParam = request.getParameter("id");
		Long hotelId = Long.parseLong(hotelIdParam);
		String name = request.getParameter("name");
		Destination destination = destinationService.findById(Long.parseLong(request.getParameter("destinationId"))).get();
		String priceParam = request.getParameter("pricePerNight");
		BigDecimal pricePerNight = new BigDecimal(priceParam);
		String availableRoomsParam = request.getParameter("availableRooms");
		int availableRooms = Integer.parseInt(availableRoomsParam);
		String description = request.getParameter("description");
		
		// Handle file upload
		String imageUrl = handleFileUpload(request);
		if (imageUrl == null) {
			// If no new file uploaded, use existing image URL
			imageUrl = request.getParameter("existingImageUrl");
		}
		
		Hotel hotel = hotelService.findById(hotelId).get();
		hotel.setName(name);
		hotel.setDestination(destination);
		hotel.setPricePerNight(pricePerNight);
		hotel.setAvailableRooms(availableRooms);
		hotel.setDescription(description);
		hotel.setImageUrl(imageUrl);
		
		hotelService.updateHotel(hotel);
		
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String hotelIdParam = request.getParameter("id");
		if(hotelIdParam != null || !hotelIdParam.isEmpty()) {
			Long hotelId = Long.parseLong(hotelIdParam);
			hotelService.deleteHotel(hotelId);
		}
		
		doGet(request, response);
	}

}
