package br.com.gestao_manutencao.entity;

import br.com.gestao_manutencao.enums.Status;
import br.com.gestao_manutencao.enums.Tipo;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

/**
 * Classe de representação de uma ordem de serviço
 */
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(
        name = "ordem_servico",
        indexes = {
                @Index(
                        name = "idx_codigo",
                        columnList = "codigo"
                )
        }
)
public class OrdemServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "ordem_servico", cascade = CascadeType.ALL)
    private Set<Equipamento> equipamentos;

    @Column(nullable = false, length = 50, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false, name = "tipo", length = 20)
    private Tipo tipo;

    @Column(nullable = false, name = "status", length = 20)
    private Status status;

    @Column(name = "data_abertura", nullable = false, columnDefinition = "DATE DEFAULT CURRENT_DATE")
    private LocalDate dataAbertura;

    @Column(name = "data_conclusao", nullable = false, columnDefinition = "DATE DEFAULT CURRENT_DATE")
    private LocalDate dataConclusao;

}