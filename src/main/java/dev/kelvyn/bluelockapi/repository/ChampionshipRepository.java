package dev.kelvyn.bluelockapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.bluelockapi.model.Championship;

public interface ChampionshipRepository extends JpaRepository<Championship, Long> {
    
}
