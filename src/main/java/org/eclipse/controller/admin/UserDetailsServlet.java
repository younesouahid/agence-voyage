package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

import org.eclipse.model.User;
import org.eclipse.services.UserService;

/**
 * Servlet implementation class UserDetailsServlet
 */
@WebServlet("/user/details")
public class UserDetailsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserService userService = new UserService();

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String userIdParam = request.getParameter("id");
		if(userIdParam != null || !userIdParam.isEmpty()) {
			Optional<User> userOpt = userService.getUserById(Long.parseLong(userIdParam));
			User user = userOpt.get();
			request.setAttribute("user", user);
		}
		else {
			request.setAttribute("user", null);
		}
		
		request.getRequestDispatcher("/user-details.jsp").forward(request, response);
	}


}
