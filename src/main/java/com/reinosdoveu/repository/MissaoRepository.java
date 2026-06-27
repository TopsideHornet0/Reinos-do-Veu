package com.reinosdoveu.repository;

import com.reinosdoveu.entity.Missao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MissaoRepository extends JpaRepository<Missao, Long> {

    List<Missao> findByCidadeId(Long cidadeId);

    Optional<Missao> findByTitulo(String titulo);

    Optional<Missao> findFirstByMissaoFinalTrue();
}