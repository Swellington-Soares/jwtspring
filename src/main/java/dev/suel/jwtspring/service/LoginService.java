package dev.suel.jwtspring.service;


import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;

    public String autenticar(String email, String senha) {
        var authService = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, senha));
        return tokenService.generateToken(email);
    }
}
