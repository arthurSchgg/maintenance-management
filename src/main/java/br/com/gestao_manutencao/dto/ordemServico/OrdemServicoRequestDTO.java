package br.com.gestao_manutencao.dto.ordemServico;

import br.com.gestao_manutencao.enums.Status;
import br.com.gestao_manutencao.enums.Tipo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

/**
 * DTO responsável por receber os dados de cadastro de uma nova ordem de serviço
 * @param codigo Código da ordem de serviço
 * @param descricao Descrição da ordem de serviço
 * @param tipo Tipo de manutenção da ordem de serviço
 * @param status Status da ordem de serviço
 * @param dataAbertura Data de abertura da ordem de serviço
 * @param dataConclusao Data de conclusão da ordem de serviço
 */
public record OrdemServicoRequestDTO(

        @NotBlank
        @Schema(
                description = "Código da ordem de serviço",
                example = "OS-0001"
        )
        String codigo,

        @NotBlank
        @Schema(
                description = "Descrição da ordem de serviço",
                example = "Notebook não liga e apresenta ruído forte na ventilação."
        )
        String descricao,

        @NotBlank
        @Schema(
                description = "Tipo de manutenção da ordem de serviço",
                example = "Preventiva"
        )
        Tipo tipo,

        @NotBlank
        @Schema(
                description = "Status da ordem de serviço",
                example = "Aberta"
        )
        Status status,

        @NotBlank
        @Schema(
                description = "Data de abertura da ordem de serviço",
                example = "2026-12-07"
        )
        LocalDate dataAbertura,

        @NotBlank
        @Schema(
                description = "Data de conclusão da ordem de serviço",
                example = "2026-12-08"
        )
        LocalDate dataConclusao

) {
}