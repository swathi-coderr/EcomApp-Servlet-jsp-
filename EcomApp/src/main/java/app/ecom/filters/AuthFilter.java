package app.ecom.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;

//@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res,
                         FilterChain chain)
            throws IOException, ServletException {
        System.out.println("\n authfilter")
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
       System.out.println("\n incoming url :"+ request.getRequestURI());
        String uri = request.getRequestURI();

        // Public resources/urls
        if (uri.endsWith("login.jsp")
                || uri.endsWith("/login")
                || uri.contains("/css/")
                || uri.contains("/js/")) {
           System.out.println("\n public resourses /urls before filter");
            chain.doFilter(req, res);
            System.out.println("\n public resourses /urls after filter");
            return;
        }

        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("username") != null) {
        	System.out.println("\n user is /logged before dofilter");
            chain.doFilter(req, res); // user is logged in
            System.out.println("\n user is /logged after dofilter");
        } else {
        	System.out.println("\n user is not logged in");
            response.sendRedirect(
                request.getContextPath() + "/login.jsp");
        }
    }
}
