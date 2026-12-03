package dev.kelvyn.bluelockapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.bluelockapi.model.PlayerEntity;

public interface PlayerRepository extends JpaRepository<PlayerEntity, Long>{
    
}
