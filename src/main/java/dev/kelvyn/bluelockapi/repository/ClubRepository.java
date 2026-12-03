package dev.kelvyn.bluelockapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.bluelockapi.model.ClubEntity;

public interface ClubRepository extends JpaRepository<ClubEntity, Long>{
    
}
