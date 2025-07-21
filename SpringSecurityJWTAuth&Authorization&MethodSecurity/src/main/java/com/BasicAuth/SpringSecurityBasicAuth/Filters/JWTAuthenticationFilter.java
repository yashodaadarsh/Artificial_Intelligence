package com.BasicAuth.SpringSecurityBasicAuth.Filters;

import com.BasicAuth.SpringSecurityBasicAuth.Service.CustomUserDetailService;
import com.BasicAuth.SpringSecurityBasicAuth.Utils.JWTUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


public class JWTAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JWTUtil jwtUtil;
    @Autowired
    private CustomUserDetailService userDetailsService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        String token = null;
        String username = null;
        System.out.println(token);
        if( authHeader != null && authHeader.startsWith("Bearer ") ){
            token = authHeader.substring(7);
//            System.out.println( "Token :- " + token);
            //extracing username
            username = jwtUtil.extractUsername(token);
        }
        //TODO validate the Token and set to Spring Context
        if( username != null && SecurityContextHolder.getContext().getAuthentication() == null ){
            // Fetching the details of the user from the database to verify them and add to the context holder
            //TODO fetch user by username
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            if( jwtUtil.validateTokenn( username , userDetails , token ) ){
//                System.out.println("Validation Sucessfull " + username + " " + userDetails);
//                System.out.println("Authorities: " + userDetails.getAuthorities());

                // TODO - validation is sucessfull add the object to the security context holder
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request)); // optional - adding request object to the securitycontextholder
                SecurityContextHolder.getContext().setAuthentication(authToken);
//                System.out.println("SecurityContextHolder set " + authToken);
            }

        }
        filterChain.doFilter(request,response);
        System.out.println("End of JWT method");
    }
}
