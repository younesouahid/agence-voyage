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
 * Servlet Filter implementation class AdminFilter
 * Filters requests to admin pages and ensures only users with ADMIN role can access them
 */
@WebFilter(urlPatterns = {
	"/admin/*",
	"/admdashboard",
	"/user-management",
	"/user/details",
	"/ReservationManagement",
	"/HotelReservationManagement",
	"/hotel-management",
	"/HotelDetailsServlet",
	"/FlightReservationManagement",
	"/flight-management",
	"/flight/details",
	"/DestinationManagementServlet",
	"/destination-management",
	"/destination/details",
	"/CircuitReservationManagement",
	"/circuit-management",
	"/CircuitDetailsServlet",
	"/jsp/admin/*"
})
public class AdminFilter extends HttpFilter implements Filter {
       
    /**
     * @see HttpFilter#HttpFilter()
     */
    public AdminFilter() {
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
			httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
			return;
		}
		
		// Get the user from session
		User user = (User) session.getAttribute("user");
		
		// Check if user has ADMIN role
		if (user.getRole() != Role.ADMIN) {
			// User is not an admin, redirect to unauthorized page or home
			httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Admin privileges required");
			return;
		}
		
		// User is admin, allow access
		chain.doFilter(request, response);
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// Filter initialization if needed
	}

}
