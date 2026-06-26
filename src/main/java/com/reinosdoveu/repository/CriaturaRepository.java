package com.reinosdoveu.repository;

import com.reinosdoveu.entity.Criatura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CriaturaRepository extends JpaRepository<Criatura, Long> {

    Optional<Criatura> findByNome(String nome);
}