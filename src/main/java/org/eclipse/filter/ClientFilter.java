package org.eclipse.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import org.eclipse.enums.Role;
import org.eclipse.model.User;

/**
 * Servlet Filter implementation class ClientFilter
 * Filters requests to client pages and ensures only authenticated users with CLIENT role can access them
 */
@WebFilter(urlPatterns = {
	"/client/*",
	"/home-client",
	"/ReservationServlet",
	"/InformationServlet",
	"/ChangePasswordServlet",
	"/traveler-servlet",
	"/HotelDetails",
	"/HotelReservationServlet",
	"/FlightDetails",
	"/FlightReservationServlet",
	"/CircuitDetails",
	"/CircuitReservationServlet",
	"/jsp/client/*"
})
public class ClientFilter extends HttpFilter implements Filter {
       
    /**
     * @see HttpFilter#HttpFilter()
     */
    public ClientFilter() {
        super();
    }

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// Filter cleanup if needed
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		HttpServletResponse httpResponse = (HttpServletResponse) response;
		
		// Get the current session
		HttpSession session = httpRequest.getSession(false);
		
		// Check if user is logged in
		if (session == null || session.getAttribute("user") == null) {
			// User is not logged in, redirect to login page
			httpResponse.sendRedirect(httpRequest.getContextPath() + "/LoginServlet");
			return;
		}
		
		// Get the user from session
		User user = (User) session.getAttribute("user");
		
		// Check if user has CLIENT role
		if (user.getRole() != Role.CLIENT) {
			// User is not a client (probably admin), redirect to their appropriate page
			if (user.getRole() == Role.ADMIN) {
				httpResponse.sendRedirect(httpRequest.getContextPath() + "/admdashboard");
			} else {
				httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Client access required");
			}
			return;
		}
		
		// User is client, allow access
		chain.doFilter(request, response);
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// Filter initialization if needed
	}

}
