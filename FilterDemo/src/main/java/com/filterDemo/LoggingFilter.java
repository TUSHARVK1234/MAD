package com.filterDemo;

 

import java.io.IOException;
import java.time.LocalDateTime;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;

@WebFilter("/welcome")
public class LoggingFilter implements Filter {

    public void init(FilterConfig config) throws ServletException {
        System.out.println("🔹 LoggingFilter initialized");
    }

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        // Pre-processing
        System.out.println(" Request received at " + LocalDateTime.now());
        String user = request.getParameter("user");
        System.out.println(" User parameter: " + user);

        // Continue request chain
        chain.doFilter(request, response);

        // Post-processing
        System.out.println(" Response sent at " + LocalDateTime.now());
    }

    public void destroy() {
        System.out.println("🛑 LoggingFilter destroyed");
    }
}
