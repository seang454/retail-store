package kh.edu.rupp.retailstore.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JwtUtil {
    private final keyUtil keyUtil;

    @Value("${jwt.access-token-expire}")
    private long accessTokenExpiration;
    @Value("${jwt.refresh-token-expire}")
    private long refreshTokenExpiration;

    public String generateToken(String subject, Collection<? extends GrantedAuthority> authorities) {
        Map<String,Object> claims = new HashMap<>();
        List<String> roles = new ArrayList<>();
        for (GrantedAuthority authority : authorities) {
            roles.add(authority.getAuthority());
        }
        claims.put("sub", subject); // using "sub" to match with Claim.getSubject()
        claims.put("roles", roles);


        return Jwts
                .builder()
                .setSubject(subject)
                .addClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + accessTokenExpiration))
                .signWith(keyUtil.getPrivateKey(),SignatureAlgorithm.RS256)
                .compact();

    }
    public String freshToken(String subject) {
        return Jwts
                .builder()
                .setSubject(subject)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + refreshTokenExpiration))
                .signWith(keyUtil.getPrivateKey(),SignatureAlgorithm.RS256)
                .compact();
    }
    //validate token from private key match with public key
    public Claims getClaimsFromToken(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(keyUtil.getPublicKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public String extractSubject(String token) {
        return getClaimsFromToken(token).getSubject();
    }
    public Boolean isAccessTokenType(String token) {
        return getClaimsFromToken(token).get("roles") != null;
    }
    public Boolean isTokenValid(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(keyUtil.getPublicKey())
                    .build()
                    .parseClaimsJws(token); //Return the parsed JWT object (containing header, payload, and signature)
            return true;
        }catch (JwtException e) {
            throw new JwtException("Invalid JWT token");
        }
    }
    public List<String> extractRoles(String token) {
        Claims claims = getClaimsFromToken(token);
        Object roles = claims.get("roles"); //match with key in HashMapper in generate token
        if (roles instanceof List<?> rolesList) {
            return rolesList.stream().map(Object::toString).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }
}
