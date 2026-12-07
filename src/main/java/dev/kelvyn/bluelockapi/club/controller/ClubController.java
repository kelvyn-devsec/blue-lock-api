package dev.kelvyn.bluelockapi.club.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import dev.kelvyn.bluelockapi.club.dto.ClubCreateRequest;
import dev.kelvyn.bluelockapi.club.dto.ClubCreateResponse;
import dev.kelvyn.bluelockapi.club.dto.ClubDeleteRequest;
import dev.kelvyn.bluelockapi.club.dto.ClubDeleteResponse;
import dev.kelvyn.bluelockapi.club.dto.ClubSearchRequest;
import dev.kelvyn.bluelockapi.club.dto.ClubSearchResponse;
import dev.kelvyn.bluelockapi.club.dto.ClubUpdateRequest;
import dev.kelvyn.bluelockapi.club.dto.ClubUpdateResponse;
import dev.kelvyn.bluelockapi.club.service.ClubService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/club")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ClubSearchResponse get(@PathVariable Long id) {
        ClubSearchRequest request = ClubSearchRequest.builder()
                .id(id)
                .build();
        return clubService.search(request);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClubCreateResponse create(@RequestBody ClubCreateRequest request) {
        return clubService.create(request);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ClubUpdateResponse update(@PathVariable Long id, @RequestBody ClubUpdateRequest request) {
        return clubService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ClubDeleteResponse delete(@PathVariable Long id) {
        ClubDeleteRequest request = ClubDeleteRequest.builder()
                .id(id)
                .build();
        return clubService.delete(request);
    }
}
