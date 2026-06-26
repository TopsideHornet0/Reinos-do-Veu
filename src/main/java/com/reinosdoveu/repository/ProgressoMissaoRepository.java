package com.reinosdoveu.repository;

import com.reinosdoveu.entity.ProgressoMissao;
import com.reinosdoveu.enums.StatusProgressoMissao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProgressoMissaoRepository extends JpaRepository<ProgressoMissao, Long> {

    Optional<ProgressoMissao> findByHeroiIdAndMissaoId(Long heroiId, Long missaoId);

    List<ProgressoMissao> findByHeroiIdAndCidadeId(Long heroiId, Long cidadeId);

    boolean existsByHeroiIdAndMissaoIdAndStatus(
            Long heroiId,
            Long missaoId,
            StatusProgressoMissao status
    );
}