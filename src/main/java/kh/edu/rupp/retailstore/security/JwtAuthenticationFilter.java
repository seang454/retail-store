package kh.edu.rupp.retailstore.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kh.edu.rupp.retailstore.exception.BaseException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String accessToken = request.getHeader("Authorization");
            if(accessToken !=null && accessToken.startsWith("Bearer ")) {
                accessToken = accessToken.substring(7); // beginIndex from "Bearer "
                Boolean isRight = jwtUtil.isTokenValid(accessToken);
                if(isRight) {
                    String uuid = jwtUtil.extractSubject(accessToken);
                    List<String> roles = jwtUtil.extractRoles(accessToken);
                    List<GrantedAuthority> authorities = roles.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(uuid,null,authorities);
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    /**
                     * Here is the authenticated user and their roles/authorities.
                     * */
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);

                }
            }
            filterChain.doFilter(request, response);

        }
        catch (JwtException jwtException) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=utf-8");
            response.resetBuffer();

            String json = new ObjectMapper().writeValueAsString(
                    BaseException.builder()
                            .code(HttpStatus.UNAUTHORIZED.toString())
                            .message(jwtException.getMessage())
                            .timeStamp(Timestamp.from(Instant.now()))
                            .build()
            );

            response.getWriter().write(json);
        }

    }
}
