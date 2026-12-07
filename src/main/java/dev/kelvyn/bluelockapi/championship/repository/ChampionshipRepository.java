package dev.kelvyn.bluelockapi.championship.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.bluelockapi.championship.model.ChampionshipEntity;

public interface ChampionshipRepository extends JpaRepository<ChampionshipEntity, Long> {
    
}
