package dev.suel.jwtspring.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.util.Assert;

import java.util.Locale;
import java.util.Objects;

@Entity
@Table(name = "permissoes")
@Getter
@Setter
@NoArgsConstructor
public class Permissao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    public void setName(String name) {
        Assert.hasText(name, "Nome do grupo não pode ser vazio.");
        Assert.doesNotContain(name.toUpperCase(Locale.ROOT), "ROLE_", "Nome do grupo não pode ter ROLE_");
        this.name = name.toUpperCase(Locale.ROOT);

    }

    public Permissao(String name) {
        setName(name);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Permissao permissao = (Permissao) o;
        return Objects.equals(getName(), permissao.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getName());
    }
}
