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
import org.eclipse.model.User;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Servlet Filter implementation class AuthFilter
 * Checks if user is authenticated before allowing access to protected resources
 */
@WebFilter("/*")
public class AuthFilter extends HttpFilter implements Filter {
	
	// List of public paths that don't require authentication
	private static final List<String> PUBLIC_PATHS = Arrays.asList(
		"/LoginServlet",
		"/login",
		"/RegisterServlet",
		"/auth/login",
		"/auth/register",
		"/css/",
		"/js/",
		"/images/",
		"/static/"
	);
       
    /**
     * @see HttpFilter#HttpFilter()
     */
    public AuthFilter() {
        super();
    }

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// Cleanup if needed
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
			throws IOException, ServletException {
		
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		HttpServletResponse httpResponse = (HttpServletResponse) response;
		
		String requestURI = httpRequest.getRequestURI();
		String contextPath = httpRequest.getContextPath();
		String path = requestURI.substring(contextPath.length());
		
		// Check if the requested path is public
		if (isPublicPath(path)) {
			chain.doFilter(request, response);
			return;
		}
		
		// Check if user is authenticated
		HttpSession session = httpRequest.getSession(false);
		User user = null;
		
		if (session != null) {
			user = (User) session.getAttribute("user");
		}
		
		// If user is not authenticated, redirect to login page
		if (user == null) {
			httpResponse.sendRedirect(contextPath + "/login");
			return;
		}
		
		// User is authenticated, continue with the request
		chain.doFilter(request, response);
	}

	/**
	 * Check if the given path is public (doesn't require authentication)
	 */
	private boolean isPublicPath(String path) {
		// Check if path matches any public path
		for (String publicPath : PUBLIC_PATHS) {
			if (path.equals(publicPath) || path.startsWith(publicPath)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// Initialization if needed
	}

}
