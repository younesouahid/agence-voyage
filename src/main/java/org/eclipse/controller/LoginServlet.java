package org.eclipse.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.eclipse.enums.Role;
import org.eclipse.model.User;
import org.eclipse.services.AuthService;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet(urlPatterns = {"/LoginServlet", "/login"})
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private AuthService authService = new AuthService();
	   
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
		
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		User user = authService.login(email, password);
		if (user != null) {
			request.getSession().setAttribute("user", user);
			if (user.getRole() == Role.ADMIN) {
				response.sendRedirect(request.getContextPath() + "/admdashboard");
				return;
			}
			response.sendRedirect(request.getContextPath() + "/home-client");
		} else {
			request.setAttribute("errorMessage", "Invalid email or password");
			request.getRequestDispatcher("/jsp/login/login-register.jsp").forward(request, response);
		}
		
	}

}