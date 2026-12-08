package br.com.gestao_manutencao.service;

import br.com.gestao_manutencao.dto.equipamento.EquipamentoRequestDTO;
import br.com.gestao_manutencao.dto.equipamento.EquipamentoResponseDTO;
import br.com.gestao_manutencao.entity.Equipamento;
import br.com.gestao_manutencao.exceptions.EquipamentoNumeroPatrimonioJaExiste;
import br.com.gestao_manutencao.mapper.EquipamentoMapper;
import br.com.gestao_manutencao.repository.EquipamentoRepository;
import br.com.gestao_manutencao.repository.OrdemServicoRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class EquipamentoService {

    private final EquipamentoRepository equipamentoRepository;
    private final OrdemServicoRepository ordemServicoRepository;
    private final EquipamentoMapper mapper;

    public EquipamentoService(EquipamentoRepository equipamentoRepository, OrdemServicoRepository ordemServicoRepository, EquipamentoMapper mapper) {
        this.equipamentoRepository = equipamentoRepository;
        this.ordemServicoRepository = ordemServicoRepository;
        this.mapper = mapper;
    }

    @Transactional
    public EquipamentoResponseDTO cadastrar(EquipamentoRequestDTO dto) {
        if(equipamentoRepository.existsByNumeroPatrimonio(dto.patrimonio())){
            throw new EquipamentoNumeroPatrimonioJaExiste("Esse número de patrimônio já existe");
        }

        Equipamento equipamento = mapper.toEntity(dto);

        return mapper.toResponseDTO(equipamentoRepository.save(equipamento));

    }

}