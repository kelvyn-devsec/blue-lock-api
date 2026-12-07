package dev.kelvyn.bluelockapi.player.service;

import org.springframework.stereotype.Service;

import dev.kelvyn.bluelockapi.club.model.ClubEntity;
import dev.kelvyn.bluelockapi.club.repository.ClubRepository;
import dev.kelvyn.bluelockapi.player.dto.PlayerCreateRequest;
import dev.kelvyn.bluelockapi.player.dto.PlayerCreateResponse;
import dev.kelvyn.bluelockapi.player.dto.PlayerSearchResponse;
import dev.kelvyn.bluelockapi.player.dto.PlayerUpdateRequest;
import dev.kelvyn.bluelockapi.player.dto.PlayerUpdateResponse;
import dev.kelvyn.bluelockapi.player.mapper.PlayerMapper;
import dev.kelvyn.bluelockapi.player.model.PlayerEntity;
import dev.kelvyn.bluelockapi.player.repository.PlayerRepository;
import lombok.*;

@Service 
@RequiredArgsConstructor 
public class PlayerService {
    
    private final PlayerRepository playerRepository;
    private final ClubRepository clubRepository;
    private final PlayerMapper playerMapper;
    
    //Salvar
    public PlayerCreateResponse create(PlayerCreateRequest request) {
    ClubEntity playerClub = clubRepository.findById(request.getClubId()).orElseThrow();

    PlayerEntity player = playerMapper.requestCreateEntity(request);
    player.setClub(playerClub);

    PlayerEntity savedPlayer = playerRepository.save(player);

    return playerMapper.responseCreateEntity(savedPlayer);
    }

    public String delete(Long id){
        PlayerEntity player = playerRepository.findById(id).orElseThrow();
        playerRepository.deleteById(id);
        return player.getName() + " com o ID " + id + "foi deletado com sucesso";
    }

    public PlayerUpdateResponse update(Long id, PlayerUpdateRequest request){
        PlayerEntity player = playerRepository.findById(id).orElseThrow();

        playerMapper.updateEntity(request, player);

        if(request.getClubId() != null){
            ClubEntity club = clubRepository.findById(request.getClubId()).orElseThrow();
            player.setClub(club);
        }
        else{
            player.setClub(null);
        }

        playerRepository.save(player);

        return PlayerUpdateResponse.builder()
        .name(player.getName())
        .age(player.getAge())
        .nationality(player.getNationality())
        .build();
    }

    public PlayerSearchResponse search(Long id){
        PlayerEntity player = playerRepository.findById(id).orElseThrow();

        return PlayerSearchResponse.builder()
        .name(player.getName())
        .age(player.getAge())
        .height(player.getHeight())
        .nationality(player.getNationality())
        .clubName(player.getClub().getName())
        .build();
    }
}
