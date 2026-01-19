package dev.suel.jwtspring.entity;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Stream;

@RequiredArgsConstructor
public class AppUserDetails implements UserDetails {
    private final Usuario usuario;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return usuario.getGrupos().stream()
                .flatMap(
                        grupo -> {
                            Stream<GrantedAuthority> grupos = Stream.of(
                                    new SimpleGrantedAuthority("ROLE_" + grupo.getName())
                            );
                            Stream<GrantedAuthority> permissoes = grupo.getPermissoes()
                                    .stream().map(
                                            p -> new SimpleGrantedAuthority(p.getName())
                                    );
                            return Stream.concat(grupos, permissoes);
                        }
                )
                .toList();
    }

    @Override
    public @Nullable String getPassword() {
        return usuario.getSenha();
    }

    @Override
    public String getUsername() {
        return usuario.getEmail();
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
