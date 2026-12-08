package br.com.gestao_manutencao.dto.tecnico;

import br.com.gestao_manutencao.entity.OrdemServico;
import br.com.gestao_manutencao.entity.OrdemTecnico;

import java.util.Set;

/**
 * DTO responsável por enviar os dados de cadastro de um novo tecnico
 * @param id Identificador único do técnico
 * @param matricula Número da matrícula do técnico
 * @param nome Nome do técnico
 * @param especialidade Especialidade do técnico
 * @param ordemTecnicos Ordens de serviço onde o técnico está vinculado
 */
public record TecnicoResponseDTO(

        Long id,

        String matricula,

        String nome,

        String especialidade,

        Set<OrdemTecnico> ordemTecnicos

) {
}