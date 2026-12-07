package br.com.gestao_manutencao.mapper;

import br.com.gestao_manutencao.dto.equipamento.EquipamentoRequestDTO;
import br.com.gestao_manutencao.dto.equipamento.EquipamentoResponseDTO;
import br.com.gestao_manutencao.entity.Equipamento;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EquipamentoMapper {

    public EquipamentoResponseDTO toResponseDTO(Equipamento equipamento) {
        return new EquipamentoResponseDTO(
                equipamento.getId(),
                equipamento.getPatrimonio(),
                equipamento.getNome(),
                equipamento.getLocalizacao(),
                equipamento.isAtivo(),
                equipamento.getOrdemServico()
        );
    }

    public Equipamento toEntity(EquipamentoRequestDTO requestDTO) {
        Equipamento equipamento = new Equipamento();

        equipamento.setPatrimonio(requestDTO.patrimonio());
        equipamento.setNome(requestDTO.nome());
        equipamento.setLocalizacao(requestDTO.localizacao());
        equipamento.setAtivo(requestDTO.ativo());

        return equipamento;
    }

    public List<EquipamentoResponseDTO> toResponseList(List<Equipamento> equipamentos){
        return equipamentos.stream()
                .map(this::toResponseDTO)
                .toList();
    }
    
}