package dev.suel.jwtspring.repository;

import dev.suel.jwtspring.entity.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrupoRepository extends JpaRepository<Grupo, Long> {
}
