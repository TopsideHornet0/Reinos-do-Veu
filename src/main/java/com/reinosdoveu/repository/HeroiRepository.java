package com.reinosdoveu.repository;

import com.reinosdoveu.entity.Heroi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HeroiRepository extends JpaRepository<Heroi, Long> {

    List<Heroi> findByJogadorId(Long jogadorId);
}