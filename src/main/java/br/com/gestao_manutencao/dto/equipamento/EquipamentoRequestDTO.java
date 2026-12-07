package br.com.gestao_manutencao.dto.equipamento;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO responsável por receber os dados de um cadastro de um novo equipamento
 * @param patrimonio Código do patrimônio do equipamento
 * @param nome Nome do equipamento
 * @param localizacao Localização do equipamento
 * @param ativo Verificação de atividade do equipamento
 */
public record EquipamentoRequestDTO(

        @NotBlank
        @Schema(
                description = "Código do patrimônio do equipamento",
                example = "PAT-00145"
        )
        Long patrimonio,

        @NotBlank
        @Schema(
                description = "Nome do equipamento",
                example = "Notebook"
        )
        String nome,

        @NotBlank
        @Schema(
                description = "Localização do equipamento",
                example = "Estoque"
        )
        String localizacao,

        @NotBlank
        @Schema(
                description = "Verificação de atividade do equipamento",
                example = "True"
        )
        boolean ativo

) {
}