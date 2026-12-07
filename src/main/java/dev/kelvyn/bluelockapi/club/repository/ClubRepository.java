package dev.kelvyn.bluelockapi.club.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.bluelockapi.club.model.ClubEntity;

public interface ClubRepository extends JpaRepository<ClubEntity, Long>{
    
}
