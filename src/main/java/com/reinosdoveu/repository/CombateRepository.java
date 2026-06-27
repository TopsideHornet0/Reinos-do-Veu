package com.reinosdoveu.repository;

import com.reinosdoveu.entity.Combate;
import com.reinosdoveu.enums.StatusCombate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CombateRepository extends JpaRepository<Combate, Long> {

    Optional<Combate> findFirstByHeroiIdAndStatusOrderByIdDesc(
            Long heroiId,
            StatusCombate status
    );
}