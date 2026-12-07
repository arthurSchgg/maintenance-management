package br.com.gestao_manutencao.dto.tecnico;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO responsável por receber os dados de cadastro de um novo tecnico
 * @param matricula Número da matrícula do técnico
 * @param nome Nome do técnico
 * @param especialidade Especialidade do técnico
 */
public record TecnicoRequestDTO(

        @NotBlank
        @Schema(
                description = "Matrícula do Técnico",
                example = "20260001"
        )
        String matricula,

        @NotBlank
        @Schema(
                description = "Nome do técnico",
                example = "Andrei da Silva"
        )
        String nome,

        @NotBlank
        @Schema(
                description = "Especialidade do técnico",
                example = "Gestão de Pessoas"
        )
        String especialidade

) {
}