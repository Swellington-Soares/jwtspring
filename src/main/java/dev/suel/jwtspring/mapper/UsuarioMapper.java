package dev.suel.jwtspring.mapper;

import dev.suel.jwtspring.dto.response.UsuarioResponseDto;
import dev.suel.jwtspring.entity.Usuario;
import dev.suel.jwtspring.repository.UsuarioRepository;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {
    public UsuarioResponseDto toUsuarioResponseDto(Usuario usuario) {
        return new UsuarioResponseDto(usuario.getId());
    }
}
