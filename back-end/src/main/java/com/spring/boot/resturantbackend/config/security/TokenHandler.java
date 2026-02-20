package com.spring.boot.resturantbackend.config.security;

import com.spring.boot.resturantbackend.dto.security.AccountDto;
import com.spring.boot.resturantbackend.exception.AppException;
import com.spring.boot.resturantbackend.exception.NotFoundException;
import com.spring.boot.resturantbackend.exception.UnauthorizedException;
import com.spring.boot.resturantbackend.services.security.AccountService;
import com.spring.boot.resturantbackend.setting.JWTToken;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.Date;
import java.util.Objects;

@Component
public class TokenHandler {
    private static final Logger log = LoggerFactory.getLogger(TokenHandler.class);

    private final String secret;
    private final Duration time;
    private final Key key;
    private final AccountService accountService;

    public TokenHandler(JWTToken jwtToken, AccountService accountService) {
        this.secret = jwtToken.getSecret();
        this.time = jwtToken.getTime() != null ? jwtToken.getTime() : Duration.ofHours(1);
        this.accountService = accountService;

        if (this.secret == null || this.secret.getBytes(StandardCharsets.UTF_8).length < 32) {
            throw new IllegalArgumentException("JWT secret must be at least 256 bits (32 bytes)");
        }
        this.key = Keys.hmacShaKeyFor(this.secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(AccountDto accountDto) {
        Date now = new Date();
        Date exp = createExpirationDate(now);

        return Jwts.builder()
                .setSubject(accountDto.getUsername())
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public AccountDto validateToken(String token) {
        if (token == null || token.isBlank()) {
            log.warn("Empty JWT token");
            throw new UnauthorizedException("token.invalid");
        }

        if (token.startsWith("Bearer ")) {
            token = token.substring(7).trim();
        }

        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            String username = claims.getSubject();
            if (username == null || username.isBlank()) {
                log.warn("JWT token has empty subject");
                throw new UnauthorizedException("token.invalid");
            }

            AccountDto accountDto = accountService.getAccountByUsername(username);
            if (Objects.isNull(accountDto)) {
                log.warn("No account found for username from token: {}", username);
                throw new NotFoundException("account.not.found");
            }

            return accountDto;

        } catch (ExpiredJwtException e) {
            log.info("JWT expired: {}", e.getMessage());
            throw new UnauthorizedException("token.expired");
        } catch (JwtException | IllegalArgumentException e) {
            log.warn("JWT invalid: {}", e.getMessage());
            throw new UnauthorizedException("token.invalid");
        } catch (NotFoundException | UnauthorizedException e) {
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error while validating token", e);
            throw new AppException("something.error", e);
        }
    }

    private Date createExpirationDate(Date date) {
        return Date.from(date.toInstant().plus(time));
    }
}
