package dev.suel.jwtspring.service;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import dev.suel.jwtspring.configuration.JwtProperty;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final JwtProperty jwtProperty;


    public String generateToken(String email) {
        return JWT.create()
                .withSubject(email)
                .withIssuer(jwtProperty.getIssuer())
                .withIssuedAt(Instant.now())
                .withExpiresAt(Instant.now().plus(jwtProperty.getExpirationMinutes(), ChronoUnit.MINUTES))
                .sign(signAlgorithm());
    }

    private Algorithm signAlgorithm() {
        return Algorithm.HMAC256(jwtProperty.getSignKey());
    }

    public String validateAndGetSubject(String token) {
        var verifier = JWT.require(signAlgorithm()).withIssuer(jwtProperty.getIssuer()).build().verify(token);
        return verifier.getSubject();
    }
}
