package dev.kelvyn.bluelockapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.bluelockapi.model.ManagerEntity;

public interface ManagerRepository extends JpaRepository<ManagerEntity, Long>{
    
}
