package br.com.gestao_manutencao.repository;

import br.com.gestao_manutencao.entity.OrdemServico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrdemServicoRepository extends JpaRepository<OrdemServico, OrdemServico> {

    Optional<OrdemServico> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);

    boolean existsByCodigoAndIdNot(String codigo, Long id);

    Page<OrdemServico> findByEquipamentoNumeroPatrimonio(String patrimonio, Pageable pageable);

}