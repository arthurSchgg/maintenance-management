package br.com.gestao_manutencao.dto.ordemServico;

import br.com.gestao_manutencao.entity.Equipamento;
import br.com.gestao_manutencao.entity.Tecnico;
import br.com.gestao_manutencao.enums.Status;
import br.com.gestao_manutencao.enums.Tipo;

import java.time.LocalDate;
import java.util.Set;

/**
 * DTO responsável por mandar os dados de cadastro de uma nova ordem de serviço
 * @param id Identificador único da ordem de serviço
 * @param equipamentos Equipamentos vinculados a ordem de serviço
 * @param codigo Código da ordem de serviço
 * @param descricao Descrição da ordem de serviço
 * @param tipo Tipo de manutenção da ordem de serviço
 * @param status Status da ordem de serviço
 * @param dataAbertura Data de abertura da ordem de serviço
 * @param dataConclusao Data de conclusão da ordem de serviço
 */
public record OrdemServicoResponseDTO(

        Long id,

        Set<Equipamento> equipamentos,

        String codigo,

        String descricao,

        Tipo tipo,

        Status status,

        LocalDate dataAbertura,

        LocalDate dataConclusao

) {
}
