package app.ecom.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;

//@WebFilter("/jsp/*")
public class JspAccessFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res,
                         FilterChain chain)
            throws IOException, ServletException {
    	
    	System.out.println("\n jspAcessFilter dofilter")

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        // Check if request is a forward (internal)
        String forwarded =
            (String) request.getAttribute(RequestDispatcher.FORWARD_REQUEST_URI);

        if (forwarded != null) {
System.out.println("\n request came via forward -> allow");
            // Request came via forward -> allow
            chain.doFilter(req, res);
        } else {
        	System.out.println("\n direct access -> block");
            // Direct access -> block
            response.sendRedirect(
                request.getContextPath() + "/jsp/login.jsp");
        }
    }
}
