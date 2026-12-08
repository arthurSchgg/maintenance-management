package br.com.gestao_manutencao.repository;

import br.com.gestao_manutencao.entity.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {

    Optional<Equipamento> findByNumeroPatrimonio(Long patrimonio);

    boolean existsByNumeroPatrimonio(Long patrimonio);

    boolean existsByNumeroPatrimonioAndIdNot(Long patrimonio, Long id);

}