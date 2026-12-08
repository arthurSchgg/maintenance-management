package br.com.gestao_manutencao.mapper;

import br.com.gestao_manutencao.dto.tecnico.TecnicoRequestDTO;
import br.com.gestao_manutencao.dto.tecnico.TecnicoResponseDTO;
import br.com.gestao_manutencao.entity.Tecnico;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class TecnicoMapper {

    public TecnicoResponseDTO toResponseDTO(Tecnico tecnico) {
        return new TecnicoResponseDTO(
                tecnico.getId(),
                tecnico.getMatricula(),
                tecnico.getNome(),
                tecnico.getEspecialidade(),
                tecnico.getOrdemTecnicos()
        );
    }

    public Tecnico toEntity(TecnicoRequestDTO requestDTO) {
        Tecnico tecnico = new Tecnico();

        tecnico.setMatricula(requestDTO.matricula());
        tecnico.setEspecialidade(requestDTO.especialidade());
        tecnico.setNome(requestDTO.nome());

        return tecnico;
    }

    public Page<TecnicoResponseDTO> toResponseList(Page<Tecnico> tecnicos) {
        return tecnicos.map(this::toResponseDTO);
    }
}
