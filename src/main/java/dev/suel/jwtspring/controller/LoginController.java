package dev.suel.jwtspring.controller;


import dev.suel.jwtspring.dto.request.LoginRequestDto;
import dev.suel.jwtspring.dto.response.LoginResponseDto;
import dev.suel.jwtspring.service.LoginService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @PostMapping
    public ResponseEntity<LoginResponseDto> login(@RequestBody @Valid LoginRequestDto dto) {
        var token = loginService.autenticar(dto.email(), dto.senha());
        return ResponseEntity.ok(new LoginResponseDto(token));
    }
}
