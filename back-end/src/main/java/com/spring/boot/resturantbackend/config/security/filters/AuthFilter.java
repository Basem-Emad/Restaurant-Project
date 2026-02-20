package com.spring.boot.resturantbackend.config.security.filters;

import com.spring.boot.resturantbackend.config.security.TokenHandler;
import com.spring.boot.resturantbackend.dto.security.AccountDto;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class AuthFilter extends OncePerRequestFilter {
    @Lazy
    @Autowired
    private TokenHandler tokenHandler;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
                filterChain.doFilter(request, response);
                return;
            }

            String authHeader = request.getHeader("Authorization");
            if (Objects.isNull(authHeader) || authHeader.trim().isEmpty()) {
                writeUnauthorized(response, "missing.authorization");
                return;
            }

            String prefix = "Bearer ";
            String token;
            if (authHeader.length() > prefix.length() && authHeader.regionMatches(true, 0, prefix, 0, prefix.length())) {
                token = authHeader.substring(prefix.length()).trim();
            } else {
                writeUnauthorized(response, "missing.authorization");
                return;
            }

            AccountDto userValidated;
            try {
                userValidated = tokenHandler.validateToken(token);
            } catch (Exception se) {
                String msg = se.getMessage() != null ? se.getMessage() : "token.invalid";
                writeUnauthorized(response, msg);
                return;
            }

            if (Objects.isNull(userValidated)) {
                writeUnauthorized(response, "token.invalid");
                return;
            }

            List<SimpleGrantedAuthority> roles = userValidated.getRoles() == null ? List.of() :
                    userValidated.getRoles().stream()
                            .map(role -> new SimpleGrantedAuthority(role.getRole()))
                            .collect(Collectors.toList());

            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                    userValidated,
                    null,
                    roles
            );
            SecurityContextHolder.getContext().setAuthentication(auth);
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            writeUnauthorized(response, "authentication.error");
        }
    }

    private void writeUnauthorized(HttpServletResponse response, String messageKey) throws IOException {
        if (response.isCommitted()) return;
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        String body = String.format("{\"error\":\"Unauthorized\",\"message\":\"%s\"}", messageKey);
        response.getWriter().write(body);
        response.getWriter().flush();
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String uri = request.getRequestURI();
        return uri.contains("/auth") ||
                uri.contains("/v3/api-docs") ||
                uri.contains("/swagger-ui") ||
                uri.contains("/swagger-ui.html") ||
                "OPTIONS".equalsIgnoreCase(request.getMethod());
    }
}
