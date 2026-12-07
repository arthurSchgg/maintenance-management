package br.com.gestao_manutencao.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Classe de representação de um tecnico
 */
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(
        name = "tecnico",
        indexes = {
                @Index(
                        name = "idx_matricula",
                        columnList = "matricula"
                )
        }
)
public class Tecnico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String matricula;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String especialidade;

    @ManyToMany
    @JoinTable(
            name = "tb_tecnico_ordem_tecnico",
            joinColumns = @JoinColumn(name = "id_tecnico"),
            inverseJoinColumns = @JoinColumn(name = "id_ordemTecnico")
    )
    private Set<OrdemTecnico> ordemTecnicos = new HashSet<>();

}