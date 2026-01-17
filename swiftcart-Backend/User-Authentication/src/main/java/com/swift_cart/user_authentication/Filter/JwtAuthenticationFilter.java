package com.swift_cart.user_authentication.Filter;

import com.swift_cart.user_authentication.Service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.lang.NonNull;

import java.io.IOException;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {


    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final HandlerExceptionResolver handlerExceptionResolver;

    public JwtAuthenticationFilter(JwtService jwtService, UserDetailsService userDetailsService, HandlerExceptionResolver handlerExceptionResolver) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.handlerExceptionResolver = handlerExceptionResolver;
    }
    @Override
    protected void doFilterInternal (
            @NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain)
            throws ServletException , IOException {
              String authorizationHeader = request.getHeader("Authorization");
               if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
                filterChain.doFilter(request, response);
            return;
        }

        try {
                  String jwtToken = authorizationHeader.substring(7);
                  String userEmail = jwtService.extractUsername(jwtToken);

                  Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
                  if (userEmail != null && authentication == null) {
                      UserDetails userDetails = userDetailsService.loadUserByUsername(userEmail);
                      if (jwtService. validateToken(jwtToken, userDetails)) {
                          UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken
                                  (userDetails, null, userDetails.getAuthorities());
                          authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                          SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                      }
                  }
                  filterChain.doFilter(request, response);
              } catch (Exception exception) {
                 handlerExceptionResolver.resolveException(request,response,null,exception);
              }
    }
}
