package dev.suel.jwtspring.controller;


import dev.suel.jwtspring.dto.request.UsuarioCadastroDto;
import dev.suel.jwtspring.dto.response.UsuarioResponseDto;
import dev.suel.jwtspring.mapper.UsuarioMapper;
import dev.suel.jwtspring.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;

    @PostMapping
    public ResponseEntity<UsuarioResponseDto> cadastrar(@RequestBody @Valid UsuarioCadastroDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                usuarioMapper.toUsuarioResponseDto(usuarioService.criarUsuario(dto))
        );
    }


    @GetMapping
    public ResponseEntity<List<UsuarioResponseDto>> listar() {
        return ResponseEntity.ok(usuarioService.getAll()
                .stream()
                .map(u -> new UsuarioResponseDto(u.getId()))
                .toList()
        );
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> testAdminPermission() {
        return ResponseEntity.ok("VOCÊ É ADMIN");
    }

    @GetMapping("/tuser")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<String> testUserPermission() {
        return ResponseEntity.ok("VOCÊ É USUÁRIO");
    }


}
