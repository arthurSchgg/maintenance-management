package br.com.gestao_manutencao.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Classe de representação de um equipamento
 */
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(
        name = "equipamento",
        indexes = {
                @Index(name = "idx_patrimonio",
                        columnList = "patrimonio"
                )
        }
)
public class Equipamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private Long patrimonio;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String localizacao;

    @Column(nullable = false)
    private boolean ativo;

    @ManyToOne
    @JoinColumn(name = "ordem_servico_id")
    private OrdemServico ordemServico;

}