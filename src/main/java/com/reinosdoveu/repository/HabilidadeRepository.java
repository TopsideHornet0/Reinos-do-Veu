package com.reinosdoveu.repository;

import com.reinosdoveu.entity.Habilidade;
import com.reinosdoveu.enums.ClasseHeroi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HabilidadeRepository extends JpaRepository<Habilidade, Long> {

    List<Habilidade> findByClassePermitida(ClasseHeroi classePermitida);

    Optional<Habilidade> findByNome(String nome);
}