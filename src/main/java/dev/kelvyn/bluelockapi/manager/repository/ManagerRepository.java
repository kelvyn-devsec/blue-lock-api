package dev.kelvyn.bluelockapi.manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.kelvyn.bluelockapi.manager.model.ManagerEntity;

public interface ManagerRepository extends JpaRepository<ManagerEntity, Long>{
    
}
