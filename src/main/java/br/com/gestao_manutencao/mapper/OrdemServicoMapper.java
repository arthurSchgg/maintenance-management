package br.com.gestao_manutencao.mapper;

import br.com.gestao_manutencao.dto.ordemServico.OrdemServicoRequestDTO;
import br.com.gestao_manutencao.dto.ordemServico.OrdemServicoResponseDTO;
import br.com.gestao_manutencao.entity.OrdemServico;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrdemServicoMapper {

    public OrdemServicoResponseDTO toResponseDTO(OrdemServico ordemServico) {
        return new OrdemServicoResponseDTO(
                ordemServico.getId(),
                ordemServico.getEquipamentos(),
                ordemServico.getCodigo(),
                ordemServico.getDescricao(),
                ordemServico.getTipo(),
                ordemServico.getStatus(),
                ordemServico.getDataAbertura(),
                ordemServico.getDataConclusao()
        );
    }

    public OrdemServico toEntity(OrdemServicoRequestDTO requestDTO) {
        OrdemServico ordemServico = new OrdemServico();

        ordemServico.setCodigo(requestDTO.codigo());
        ordemServico.setDescricao(requestDTO.descricao());
        ordemServico.setTipo(requestDTO.tipo());
        ordemServico.setStatus(requestDTO.status());
        ordemServico.setDataAbertura(requestDTO.dataAbertura());
        ordemServico.setDataConclusao(requestDTO.dataConclusao());

        return ordemServico;
    }

    public List<OrdemServicoResponseDTO> toResponseList(List<OrdemServico> ordemServicos) {
        return ordemServicos.stream()
                .map(this::toResponseDTO)
                .toList();
    }

}