package dev.kelvyn.bluelockapi.championship.controller;

import org.springframework.web.bind.annotation.RestController;

import dev.kelvyn.bluelockapi.championship.dto.ChampionshipCreateRequest;
import dev.kelvyn.bluelockapi.championship.dto.ChampionshipCreateResponse;
import dev.kelvyn.bluelockapi.championship.dto.ChampionshipSearchResponse;
import dev.kelvyn.bluelockapi.championship.dto.ChampionshipUpdateRequest;
import dev.kelvyn.bluelockapi.championship.dto.ChampionshipUpdateResponse;
import dev.kelvyn.bluelockapi.championship.service.ChampionshipService;
import lombok.*;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/championship")
@RequiredArgsConstructor 
public class ChampionshipController {
    
    private final ChampionshipService championshipService;

    @GetMapping("/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public ChampionshipSearchResponse get(@PathVariable Long id) {
        return championshipService.search(id);
    }
    
    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public ChampionshipCreateResponse post(@RequestBody ChampionshipCreateRequest request) {
        return championshipService.create(request);
    }
    
    @PutMapping("/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public ChampionshipUpdateResponse put(@PathVariable Long id, @RequestBody ChampionshipUpdateRequest request) {
        return championshipService.update(request, id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus (code = HttpStatus.NO_CONTENT)
    public void deleteMethodName(@PathVariable Long id){
        championshipService.delete(id);
    }
}
