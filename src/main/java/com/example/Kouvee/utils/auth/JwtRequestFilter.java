package com.example.Kouvee.utils.auth;

import com.example.Kouvee.models.user.User;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@Configuration
public class JwtRequestFilter {


    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    UserServiceImpl userService;

    public User doFilterInternal(HttpServletRequest request, UserFilterType userFilterType, String requestTokenHeader)
            throws ServletException, IOException {
        String username = null;
        String jwtToken = null;
        // JWT Token is in the form "Bearer token". Remove Bearer word and get
        // only the Token
        if (requestTokenHeader != null && requestTokenHeader.startsWith("Bearer ")) {
            jwtToken = requestTokenHeader.substring(7);
            try {
                username = jwtTokenUtil.getUsernameFromToken(jwtToken);
            } catch (IllegalArgumentException e) {
                System.out.println("Unable to get JWT Token");
            } catch (ExpiredJwtException e) {
                System.out.println("JWT Token has expired");
            }
        }
        else {
            System.out.println("JWT Token is empty or does not begin with Bearer String");
        }		// Once we get the token validate it.
        if (username != null) {
            User userDetails = this.userService.findByUsername(username);
            // if token is valid configure Spring Security to manually set
            // authentication

            UserFilter.UserFilterFactory userFilterFactory = new UserFilter.UserFilterFactory();

            if (jwtTokenUtil.validateToken(jwtToken, userDetails) && userFilterFactory.create(userFilterType).filter(userDetails)) {
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);


                return userDetails;
            }
        }
        return  null;

    }
}