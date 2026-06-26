package com.reinosdoveu.repository;

import com.reinosdoveu.entity.ProgressoCidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProgressoCidadeRepository extends JpaRepository<ProgressoCidade, Long> {

    Optional<ProgressoCidade> findByHeroiIdAndCidadeId(Long heroiId, Long cidadeId);

    List<ProgressoCidade> findByHeroiId(Long heroiId);
}