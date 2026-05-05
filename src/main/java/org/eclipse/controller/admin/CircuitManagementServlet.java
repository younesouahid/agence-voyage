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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.model.Circuit;
import org.eclipse.model.Destination;
import org.eclipse.services.CircuitService;
import org.eclipse.services.DestinationService;

/**
 * Servlet implementation class CircuitManagementServlet
 */
@WebServlet("/circuit-management")
@MultipartConfig(
	fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
	maxFileSize = 1024 * 1024 * 10,       // 10MB
	maxRequestSize = 1024 * 1024 * 50     // 50MB
)
public class CircuitManagementServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CircuitService circuitService = new CircuitService();
	private DestinationService destinationService = new DestinationService();
	private static final String UPLOAD_DIR = "uploads/circuits";
       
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
			String uniqueFileName = "circuit_" + timestamp + extension;
			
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
		
		List<Circuit> circuits = circuitService.getAllCircuits();
		request.setAttribute("circuits", circuits);
		request.getRequestDispatcher("/jsp/admin/circuitOffer.jsp").forward(request, response);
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
			String description = request.getParameter("description");
			int durationDays = Integer.parseInt(request.getParameter("duration"));
			LocalDate departureDate = LocalDate.parse(request.getParameter("departureTime"));
			String priceParam = request.getParameter("price");
			BigDecimal price = new BigDecimal(priceParam);
			String country = request.getParameter("country");
			
			// Handle file upload
			String imageUrl = handleFileUpload(request);
			if (imageUrl == null) {
				// If no file uploaded, check for existing image URL
				imageUrl = request.getParameter("existingImageUrl");
			}
			
			Circuit circuit = new Circuit(name, description, durationDays, price, departureDate, imageUrl, country);
			circuitService.createCircuit(circuit);
		}
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest, HttpServletResponse)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String circuitIdParam = request.getParameter("id");
		Long circuitId = Long.parseLong(circuitIdParam);
		String name = request.getParameter("name");
		String description = request.getParameter("description");
		int durationDays = Integer.parseInt(request.getParameter("duration"));
		LocalDate departureDate = LocalDate.parse(request.getParameter("departureTime"));
		String priceParam = request.getParameter("price");
		BigDecimal price = new BigDecimal(priceParam);
		String country = request.getParameter("country");
		
		// Handle file upload
		String imageUrl = handleFileUpload(request);
		if (imageUrl == null) {
			// If no new file uploaded, use existing image URL
			imageUrl = request.getParameter("existingImageUrl");
		}
		
		Circuit circuit = circuitService.findById(circuitId).get();
		circuit.setName(name);
		circuit.setDescription(description);
		circuit.setDuration(durationDays);
		circuit.setStartDate(departureDate);
		circuit.setPrice(price);
		circuit.setImageUrl(imageUrl);
		circuit.setCountry(country);
		circuitService.updateCircuit(circuit);
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest, HttpServletResponse)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String circuitIdParam = request.getParameter("id");
		Long circuitId = Long.parseLong(circuitIdParam);
		circuitService.deleteCircuit(circuitId);
		doGet(request, response);
	}

}
