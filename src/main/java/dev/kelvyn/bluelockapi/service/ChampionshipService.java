package dev.kelvyn.bluelockapi.service;

import org.springframework.stereotype.Service;

import dev.kelvyn.bluelockapi.model.Championship;
import dev.kelvyn.bluelockapi.repository.ChampionshipRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class ChampionshipService {
    private final ChampionshipRepository championshipRepository;

    public Championship findChampionship(Long id){
        return championshipRepository.findById(id).orElseThrow();
    }
}
