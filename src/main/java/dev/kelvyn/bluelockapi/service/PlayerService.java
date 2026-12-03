package dev.kelvyn.bluelockapi.service;

import org.springframework.stereotype.Service;

import dev.kelvyn.bluelockapi.dto.player.PlayerCreateRequest;
import dev.kelvyn.bluelockapi.dto.player.PlayerCreateResponse;
import dev.kelvyn.bluelockapi.dto.player.PlayerUpdateRequest;
import dev.kelvyn.bluelockapi.mapper.PlayerMapper;
import dev.kelvyn.bluelockapi.model.ClubEntity;
import dev.kelvyn.bluelockapi.model.PlayerEntity;
import dev.kelvyn.bluelockapi.repository.ClubRepository;
import dev.kelvyn.bluelockapi.repository.PlayerRepository;
import lombok.*;

@Service 
@RequiredArgsConstructor 
public class PlayerService {
    
    private final PlayerRepository playerRepository;
    private final ClubRepository clubRepository;
    private final PlayerMapper playerMapper;
    
    //Salvar
    public PlayerCreateResponse create(PlayerCreateRequest request){
    
        PlayerEntity player = new PlayerEntity();
        PlayerCreateResponse response = new PlayerCreateResponse();

        ClubEntity playerClub = clubRepository.findById(request.getClubId()).orElseThrow();
        
        //PlayerEntity SETS
        player.setName(request.getName());
        player.setAge(request.getAge());
        player.setNationality(request.getNationality());
        player.setHeight(request.getHeight());
        player.setPlayerPosition(request.getPlayerPosition());
        player.setSalary(request.getSalary());
        player.setRetiree(request.getRetiree());

        player.setOverall(request.getOverall());
        player.setShoot(request.getShoot());
        player.setAcceleration(request.getAcceleration());
        player.setVelocity(request.getVelocity());
        player.setAgility(request.getAgility());
        player.setDefence(request.getDefence());
        player.setPass(request.getPass());
        player.setDribble(request.getDribble());
        player.setClub(playerClub);
        
        playerRepository.save(player);

        //PlayerResponse SETS
        response.setId(player.getId());
        response.setName(player.getName());
        response.setAge(player.getAge());
        response.setNationality(player.getNationality());
        response.setHeight(player.getHeight());
        response.setOverall(player.getOverall());
        response.setPlayerPosition(player.getPlayerPosition());
        return response;
    }

    public String delete(Long id){
        PlayerEntity player = playerRepository.findById(id).orElseThrow();
        playerRepository.deleteById(id);
        return player.getName() + " com o ID " + id + "foi deletado com sucesso";
    }

    public void update(Long id, PlayerUpdateRequest request){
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
    }

    public void search(){
        
    }

}
