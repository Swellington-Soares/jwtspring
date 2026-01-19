package dev.suel.jwtspring.service;

import dev.suel.jwtspring.dto.request.UsuarioCadastroDto;
import dev.suel.jwtspring.dto.response.UsuarioResponseDto;
import dev.suel.jwtspring.entity.Usuario;
import dev.suel.jwtspring.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;

    public Usuario criarUsuario(UsuarioCadastroDto data) {
        var usuario = new Usuario();
        usuario.setEmail(data.email());
        usuario.setSenha(passwordEncoder.encode(data.senha()));
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> getAll() {
        return usuarioRepository.findAll();
    }
}
