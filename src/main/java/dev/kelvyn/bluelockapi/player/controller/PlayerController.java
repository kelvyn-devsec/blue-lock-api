package dev.kelvyn.bluelockapi.player.controller;

import org.springframework.web.bind.annotation.RestController;

import dev.kelvyn.bluelockapi.player.dto.PlayerCreateRequest;
import dev.kelvyn.bluelockapi.player.dto.PlayerCreateResponse;
import dev.kelvyn.bluelockapi.player.dto.PlayerSearchResponse;
import dev.kelvyn.bluelockapi.player.dto.PlayerUpdateRequest;
import dev.kelvyn.bluelockapi.player.dto.PlayerUpdateResponse;
import dev.kelvyn.bluelockapi.player.service.PlayerService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/player")
@RequiredArgsConstructor 
public class PlayerController {

    private final PlayerService playerService;


    @GetMapping("/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public PlayerSearchResponse get(@PathVariable Long id) {
        return playerService.search(id);
    }
    

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public PlayerCreateResponse create(@RequestBody PlayerCreateRequest request){
        return playerService.create(request);
    }

    @PutMapping("/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public PlayerUpdateResponse putMethodName(@PathVariable Long id, @RequestBody PlayerUpdateRequest request) {
        return playerService.update(id, request);
    }
    
    @DeleteMapping("/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public String delete(@PathVariable Long id){
        return playerService.delete(id);
    }
}
