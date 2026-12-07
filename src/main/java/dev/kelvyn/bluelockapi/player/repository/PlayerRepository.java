package dev.kelvyn.bluelockapi.player.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.bluelockapi.player.model.PlayerEntity;

public interface PlayerRepository extends JpaRepository<PlayerEntity, Long>{
    
}
