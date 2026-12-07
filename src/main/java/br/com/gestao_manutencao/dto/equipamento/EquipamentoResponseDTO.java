package br.com.gestao_manutencao.dto.equipamento;

import br.com.gestao_manutencao.entity.OrdemServico;

/**
 * DTO responsável por mandar os dados de um cadastro de um novo equipamento
 * @param id Identificador único do equipamento
 * @param patrimonio Código do patrimônio do equipamento
 * @param nome Nome do equipamento
 * @param localizacao Localização do equipamento
 * @param ativo Verificação de atividade do equipamento
 * @param ordemServico Ordem de serviço vinculada ao equipamento
 */
public record EquipamentoResponseDTO(

        Long id,

        Long patrimonio,

        String nome,

        String localizacao,

        boolean ativo,

        OrdemServico ordemServico

) {
}
