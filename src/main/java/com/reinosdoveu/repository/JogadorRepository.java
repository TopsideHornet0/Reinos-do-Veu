package com.reinosdoveu.repository;

import com.reinosdoveu.entity.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JogadorRepository extends JpaRepository<Jogador, Long> {

    Optional<Jogador> findByEmail(String email);

    boolean existsByEmail(String email);
}