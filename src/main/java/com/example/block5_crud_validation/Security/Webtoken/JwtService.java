package com.example.block5_crud_validation.Security.Webtoken;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class JwtService {

    // This SecretKey has been obtained executing the code of JwtSecretMaker in test directory
    private static final String SECRET="204AB02C45751EB11C788487E5E8825FE001651C9158CF61C7F77559F482635794A0BB98896F08A87BC092856E28F6A715CC306BFA4C34F9F9F0F76DB4FC3970";
    private static final long VALIDITY = TimeUnit.MINUTES.toMillis(30);

    // Generates a signed JWT token that contains information about the user, such as username and roles
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();

        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        claims.put("roles", roles);

        return Jwts.builder()
                // Set the username
                .subject(userDetails.getUsername())
                // Set the created date
                .issuedAt(Date.from(Instant.now()))
                // Set expiration date
                .expiration(Date.from(Instant.now().plusMillis(VALIDITY)))
                // Set claims
                .claims(claims)
                // Sign the token using secret key
                .signWith(generateKey())
                // Generate the token jwt
                .compact();
    }

    // This method generates a secret key that is used to sign the JWT
    private SecretKey generateKey() {
        byte[] decodedKey = Base64.getDecoder().decode(SECRET);
        return Keys.hmacShaKeyFor(decodedKey);
    }

    // This method extract username of the JWT token
    public String extractUsername(String jwt){
        Claims claims = getClaims(jwt);

        return claims.getSubject();
    }

    // Get the claims of the JWT
    private Claims getClaims(String jwt) {
        // This creates an analyzer of JWT
        return Jwts.parser()
                // Set the secret key used to sign the jwt
                .verifyWith(generateKey())
                // Build the jwt analyzer  with the established configuration
                .build()
                // Analyze the jwt and get the claims signed by it
                .parseSignedClaims(jwt)
                // Extract the body of the Jwt that contains the user claims.
                .getPayload();
    }

    // Verify if the token is valid checking the expiration date
    public boolean isTokenValid(String jwt){
        Claims claims = getClaims(jwt);
        return claims.getExpiration().after(new Date());
    }

    public List<String> extractRoles(String jwt){
        Claims claims = getClaims(jwt);
        return (List<String>) claims.get("roles");
    }
}
