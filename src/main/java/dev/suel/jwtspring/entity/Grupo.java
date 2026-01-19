package dev.suel.jwtspring.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.util.Assert;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "grupos")
@Getter
@Setter
@NoArgsConstructor
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    public String getName() {
        return name.toUpperCase(Locale.ROOT);
    }


    @ManyToMany(fetch =  FetchType.EAGER)
    @JoinTable(
            name = "grupo_permissoes",
            joinColumns = @JoinColumn(name = "grupo_id"),
            inverseJoinColumns = @JoinColumn(name = "permissao_id")
    )
    private Set<Permissao> permissoes;

    public void setName(String name) {
        Assert.hasText(name, "Nome do grupo não pode ser vazio.");
        Assert.doesNotContain(name.toUpperCase(Locale.ROOT), "ROLE_", "Nome do grupo não pode ter ROLE_");
        this.name = name.toUpperCase(Locale.ROOT);

    }

    public Grupo(String name) {
       setName(name);
    }

    public void addPermissao(Permissao permissao) {
        if (permissao == null || permissao.getId() == null)
            throw new IllegalArgumentException("Permissão inválida.");
        permissoes.add(permissao);
    }

    public void removePermissaoByName(String name) {
        permissoes.removeIf(p -> p.getName().equals(name));
    }

    public void removePermissao(Permissao permissao) {
        permissoes.remove(permissao);
    }

    public void addPermissoes(List<Permissao> permissaoList) {
        permissaoList.forEach(this::addPermissao);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Grupo grupo = (Grupo) o;
        return Objects.equals(getName(), grupo.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getName());
    }
}
