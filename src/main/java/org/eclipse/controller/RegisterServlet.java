package org.eclipse.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.eclipse.model.User;
import org.eclipse.services.AuthService;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	AuthService authService = new AuthService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.getRequestDispatcher("/jsp/login/login-register.jsp").forward(request, response);

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Get form parameters
		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String phoneNumber = request.getParameter("phoneNumber");
		
		try {
			// Create new user object
			User newUser = new User();
			newUser.setFirstName(firstName);
			newUser.setLastName(lastName);
			newUser.setEmail(email);
			newUser.setPassword(password);
			newUser.setPhoneNumber(phoneNumber);
			
			// Register the user (role will be set to CLIENT by default in AuthService)
			User registeredUser = authService.registerUser(newUser);
			
			// Store user in session
			request.getSession().setAttribute("user", registeredUser);
			
			// Redirect to home page
			response.sendRedirect(request.getContextPath() + "/home-client");
			
		} catch (IllegalArgumentException e) {
			// Handle registration errors (e.g., email already exists)
			request.setAttribute("errorMessage", e.getMessage());
			request.getRequestDispatcher("/jsp/login/login-register.jsp").forward(request, response);
		} catch (Exception e) {
			// Handle unexpected errors
			request.setAttribute("errorMessage", "Registration failed. Please try again.");
			request.getRequestDispatcher("/jsp/login/login-register.jsp").forward(request, response);
		}
	}

}
