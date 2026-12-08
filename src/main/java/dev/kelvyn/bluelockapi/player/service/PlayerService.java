package dev.kelvyn.bluelockapi.player.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import dev.kelvyn.bluelockapi.club.model.ClubEntity;
import dev.kelvyn.bluelockapi.club.repository.ClubRepository;
import dev.kelvyn.bluelockapi.player.dto.PlayerCreateRequest;
import dev.kelvyn.bluelockapi.player.dto.PlayerCreateResponse;
import dev.kelvyn.bluelockapi.player.dto.PlayerSearchResponse;
import dev.kelvyn.bluelockapi.player.dto.PlayerUpdateRequest;
import dev.kelvyn.bluelockapi.player.dto.PlayerUpdateResponse;
import dev.kelvyn.bluelockapi.player.enums.PlayerPosition;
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
        PlayerPosition pp = request.getPlayerPosition();

        BigDecimal overralTotal = 
        BigDecimal.valueOf(request.getShoot()).multiply(pp.getShoot())
        .add(BigDecimal.valueOf(request.getAcceleration()).multiply(pp.getAcceleration()))
        .add(BigDecimal.valueOf(request.getVelocity()).multiply(pp.getVelocity()))
        .add(BigDecimal.valueOf(request.getPhysical()).multiply(pp.getPhysical()))
        .add(BigDecimal.valueOf(request.getDefence()).multiply(pp.getDefence()))
        .add(BigDecimal.valueOf(request.getPass()).multiply(pp.getPass()))
        .add(BigDecimal.valueOf(request.getDribble()).multiply(pp.getDribble()));

        player.setOverall(overralTotal.intValue());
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

        playerRepository.save(player);

        return PlayerUpdateResponse.builder()
                .id(player.getId())
                .name(player.getName())
                .nationality(player.getNationality())
                .age(player.getAge())
                .build();
    }

    public PlayerSearchResponse search(Long id){
        PlayerEntity player = playerRepository.findById(id).orElseThrow();

        return PlayerSearchResponse.builder()
                .id(player.getId())
                .name(player.getName())
                .nationality(player.getNationality())
                .age(player.getAge())
                .height(player.getHeight())
                .build();
    }
}
