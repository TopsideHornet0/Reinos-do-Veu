package com.reinosdoveu.repository;

import com.reinosdoveu.entity.Criatura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CriaturaRepository extends JpaRepository<Criatura, Long> {
}