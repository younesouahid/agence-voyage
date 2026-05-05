package org.eclipse.controller.admin;

import jakarta.servlet.ServletException;



import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.eclipse.enums.Role;
import org.eclipse.model.User;
import org.eclipse.services.UserService;

/**
 * Servlet implementation class UserManagementServlet
 */
@WebServlet("/user-management")
public class UserManagementServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserService userService = new UserService();
       
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		List<User> users = userService.getAllUsers();
		request.setAttribute("users", users);
		request.getRequestDispatcher("/jsp/admin/users.jsp").forward(request, response);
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
			String firstName = request.getParameter("firstName");
			String lastName = request.getParameter("lastName");
			String email = request.getParameter("email");
			String password = request.getParameter("password");
			String phoneNumber = request.getParameter("phoneNumber");
			String role = request.getParameter("role");
			Role roleEnum;
			if (role == "ADMIN") {
				roleEnum = Role.ADMIN;
			} else {
				roleEnum = Role.CLIENT;
			}
			User newUser = new User(firstName, lastName, email, password, phoneNumber, roleEnum);
			userService.createUser(newUser);
		}
		
		
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doPut(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String paramId = request.getParameter("id");
		Long userId = Long.parseLong(paramId);
		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String email = request.getParameter("email");
		String phoneNumber = request.getParameter("phoneNumber");
		String role = request.getParameter("role");
		String password = request.getParameter("password");
		
		User user = userService.getUserById(userId).get();
		
		if (user != null) {
			user.setFirstName(firstName);
			user.setLastName(lastName);
			user.setEmail(email);
			user.setPhoneNumber(phoneNumber);
			if (role == "admin") {
				user.setRole(Role.ADMIN);
			} else {
				user.setRole(Role.CLIENT);
			}
			if (password != null && !password.isEmpty()) {
				user.setPassword(password);
			}
			userService.updateUser(user);
		}
		
		doGet(request, response);
	}

	/**
	 * @see HttpServlet#doDelete(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String paramId = request.getParameter("id");
		Long userId = Long.parseLong(paramId);
		
		if (userId != null && userId > 0) {
			userService.deleteUser(userId);
		}
		
		doGet(request, response);
	}

}