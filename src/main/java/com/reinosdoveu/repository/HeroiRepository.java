package com.reinosdoveu.repository;

import com.reinosdoveu.entity.Heroi;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HeroiRepository extends JpaRepository<Heroi, Long> {
}