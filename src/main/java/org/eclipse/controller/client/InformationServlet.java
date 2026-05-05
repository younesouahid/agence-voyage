package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import org.eclipse.model.User;
import org.eclipse.services.UserService;

/**
 * Servlet implementation class InformationServlet
 */
@WebServlet("/InformationServlet")
public class InformationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserService userService;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public InformationServlet() {
        super();
        this.userService = new UserService();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		User currentUser = (User) session.getAttribute("user");
		
		// Check if user is logged in
		if (currentUser == null) {
			response.sendRedirect(request.getContextPath() + "/login.jsp");
			return;
		}
		
		try {
			// Get form parameters
			String firstName = request.getParameter("firstName");
			String lastName = request.getParameter("lastName");
			String email = request.getParameter("email");
			String phoneNumber = request.getParameter("phoneNumber");
			
			// Validate input
			if (firstName == null || firstName.trim().isEmpty() ||
				lastName == null || lastName.trim().isEmpty() ||
				email == null || email.trim().isEmpty()) {
				request.setAttribute("error", "First name, last name, and email are required fields.");
				request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
				return;
			}
			
			// Update user object
			currentUser.setFirstName(firstName.trim());
			currentUser.setLastName(lastName.trim());
			currentUser.setEmail(email.trim());
			currentUser.setPhoneNumber(phoneNumber != null ? phoneNumber.trim() : null);
			
			// Update in database
			User updatedUser = userService.updateUser(currentUser);
			
			// Update session with new data
			session.setAttribute("user", updatedUser);
			
			// Set success message and redirect
			session.setAttribute("success", "Profile updated successfully!");
			response.sendRedirect(request.getContextPath() + "/InformationServlet");
			
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "An error occurred while updating your profile: " + e.getMessage());
			request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
		}
	}

}
