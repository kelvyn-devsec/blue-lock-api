package dev.kelvyn.bluelockapi.championship.service;

import org.springframework.stereotype.Service;

import dev.kelvyn.bluelockapi.championship.dto.ChampionshipCreateRequest;
import dev.kelvyn.bluelockapi.championship.dto.ChampionshipCreateResponse;
import dev.kelvyn.bluelockapi.championship.dto.ChampionshipSearchResponse;
import dev.kelvyn.bluelockapi.championship.dto.ChampionshipUpdateRequest;
import dev.kelvyn.bluelockapi.championship.dto.ChampionshipUpdateResponse;
import dev.kelvyn.bluelockapi.championship.model.ChampionshipEntity;
import dev.kelvyn.bluelockapi.championship.repository.ChampionshipRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class ChampionshipService {
    private final ChampionshipRepository championshipRepository;

    public ChampionshipSearchResponse search(Long id){
        ChampionshipEntity championship = championshipRepository.findById(id).orElseThrow();

        return ChampionshipSearchResponse.builder()
        .id(championship.getId())
        .name(championship.getName())
        .description(championship.getDescription())
        .build();
    }

    public ChampionshipCreateResponse create(ChampionshipCreateRequest request){
        ChampionshipEntity championshipEntity = ChampionshipEntity.builder()
        .name(request.getName())
        .description(request.getDescription())
        .build();

        championshipRepository.save(championshipEntity);

        return ChampionshipCreateResponse.builder()
        .id(championshipEntity.getId())
        .name(championshipEntity.getName())
        .description(championshipEntity.getDescription())
        .build();
    }

    public String delete(Long id){
        championshipRepository.deleteById(id);
        return "O campeonaot" + id + "foi deletado com sucesso";
    }

    public ChampionshipUpdateResponse update(ChampionshipUpdateRequest request, Long id){
        ChampionshipEntity chEntity = championshipRepository.findById(id).orElseThrow();

        if(chEntity.getName() != null){
            chEntity.setName(request.getName());
        }
        if(chEntity.getDescription() != null){
            chEntity.setDescription(request.getDescription());
        }

        championshipRepository.save(chEntity);

        return ChampionshipUpdateResponse.builder()
        .name(request.getName())
        .description(request.getDescription())
        .build();
    }
}
