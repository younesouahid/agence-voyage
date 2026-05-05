package org.eclipse.controller.client;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import org.eclipse.model.User;
import org.eclipse.services.AuthService;

/**
 * Servlet implementation class ChangePasswordServlet
 */
@WebServlet("/ChangePasswordServlet")
public class ChangePasswordServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AuthService authService;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChangePasswordServlet() {
        super();
        this.authService = new AuthService();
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
			String currentPassword = request.getParameter("currentPassword");
			String newPassword = request.getParameter("newPassword");
			String confirmPassword = request.getParameter("confirmPassword");
			
			// Validate input
			if (currentPassword == null || currentPassword.trim().isEmpty() ||
				newPassword == null || newPassword.trim().isEmpty() ||
				confirmPassword == null || confirmPassword.trim().isEmpty()) {
				request.setAttribute("passwordError", "All password fields are required.");
				request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
				return;
			}
			
			// Check if new password and confirm password match
			if (!newPassword.equals(confirmPassword)) {
				request.setAttribute("passwordError", "New password and confirm password do not match.");
				request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
				return;
			}
			
			// Check password length
			if (newPassword.length() < 8) {
				request.setAttribute("passwordError", "New password must be at least 8 characters long.");
				request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
				return;
			}
			
			// Check if new password is different from current
			if (currentPassword.equals(newPassword)) {
				request.setAttribute("passwordError", "New password must be different from current password.");
				request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
				return;
			}
			
			// Change password using AuthService
			authService.changePassword(currentUser.getId(), currentPassword, newPassword);
			
			// Set success message and redirect
			session.setAttribute("passwordSuccess", "Password changed successfully!");
			response.sendRedirect(request.getContextPath() + "/InformationServlet");
			
		} catch (IllegalArgumentException e) {
			// Handle specific validation errors from AuthService
			request.setAttribute("passwordError", e.getMessage());
			request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("passwordError", "An error occurred while changing your password: " + e.getMessage());
			request.getRequestDispatcher("/jsp/client/edit-information.jsp").forward(request, response);
		}
	}

}
