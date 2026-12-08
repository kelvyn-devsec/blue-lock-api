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
        .yearEdition(championship.getYearEdition())
        .countryCode(championship.getCountryCode())
        .build();
    }

    public ChampionshipCreateResponse create(ChampionshipCreateRequest request){
        ChampionshipEntity championshipEntity = ChampionshipEntity.builder()
        .name(request.getName())
        .description(request.getDescription())
        .yearEdition(request.getYearEdition())
        .countryCode(request.getCountryCode())
        .build();

        championshipEntity = championshipRepository.save(championshipEntity);

        return ChampionshipCreateResponse.builder()
        .id(championshipEntity.getId())
        .name(championshipEntity.getName())
        .description(championshipEntity.getDescription())
        .yearEdition(championshipEntity.getYearEdition())
        .countryCode(championshipEntity.getCountryCode())
        .build();
    }

    public String delete(Long id){
        championshipRepository.deleteById(id);
        return "O campeonaot" + id + "foi deletado com sucesso";
    }

    public ChampionshipUpdateResponse update(ChampionshipUpdateRequest request, Long id){
        ChampionshipEntity chEntity = championshipRepository.findById(id).orElseThrow();

        if(request.getName() != null){
            chEntity.setName(request.getName());
        }
        if(request.getDescription() != null){
            chEntity.setDescription(request.getDescription());
        }
        if(request.getYearEdition() != null){
            chEntity.setYearEdition(request.getYearEdition());
        }
        if(request.getCountryCode() != null){
            chEntity.setCountryCode(request.getCountryCode());
        }

        chEntity = championshipRepository.save(chEntity);

        return ChampionshipUpdateResponse.builder()
        .id(chEntity.getId())
        .name(chEntity.getName())
        .description(chEntity.getDescription())
        .yearEdition(chEntity.getYearEdition())
        .countryCode(chEntity.getCountryCode())
        .build();
    }
}
