package dev.suel.jwtspring.repository;

import dev.suel.jwtspring.entity.Permissao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissaoRepository extends JpaRepository<Permissao, Long> {
}
