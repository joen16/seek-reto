package pe.seek.reto.jrojas.config.filter;

import java.io.IOException;
import java.util.Base64;
import java.util.Enumeration;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pe.seek.reto.jrojas.controller.AuthController;
import pe.seek.reto.jrojas.service.impl.JwtServiceImpl;

@Component
public class JWTAuthorizationFilter extends OncePerRequestFilter {

	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	
	@Autowired
	private HandlerExceptionResolver handlerExceptionResolver;
	@Autowired
    private JwtServiceImpl jwtService;
	@Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
        @NonNull HttpServletRequest request,
        @NonNull HttpServletResponse response,
        @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
       	String methodName ="JWTAuthorizationFilter.doFilterInternal ";
        logger.debug(methodName + "Init");   
        
        final String authHeader = request.getHeader("Authorization");

        Enumeration<String> headers = request.getHeaderNames();
        while (headers.hasMoreElements()) {
            String header = headers.nextElement();
            logger.debug("Header: {} = {}", header, request.getHeader(header));
        }
        
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            final String jwt = authHeader.substring(7);
            final String userEmail = jwtService.extractUsername(jwt);

            //Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (userEmail != null) {
            //if (userEmail != null && authentication == null) {
                UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

                if (jwtService.isTokenValid(jwt, userDetails)) {
                    SimpleGrantedAuthority role = new SimpleGrantedAuthority(userDetails.getUsername());
                    Authentication auth = new UsernamePasswordAuthenticationToken(userDetails, null, List.of(role));
                    SecurityContextHolder.getContext().setAuthentication(auth);                   
                }
            }
            logger.debug(methodName + "End");
            Enumeration<String> headers2 = request.getHeaderNames();
            while (headers2.hasMoreElements()) {
                String header = headers2.nextElement();
                logger.debug("Header: {} = {}", header, request.getHeader(header));
            }
            filterChain.doFilter(request, response);
        } catch (Exception exception) {
        	logger.error("Error al validar token",exception);
            handlerExceptionResolver.resolveException(request, response, null, exception);
        }
    }
    
   

}