package dev.kelvyn.bluelockapi.club.service;

import org.springframework.stereotype.Service;

import dev.kelvyn.bluelockapi.championship.repository.ChampionshipRepository;
import dev.kelvyn.bluelockapi.club.dto.ClubCreateRequest;
import dev.kelvyn.bluelockapi.club.dto.ClubCreateResponse;
import dev.kelvyn.bluelockapi.club.dto.ClubDeleteRequest;
import dev.kelvyn.bluelockapi.club.dto.ClubDeleteResponse;
import dev.kelvyn.bluelockapi.club.dto.ClubSearchRequest;
import dev.kelvyn.bluelockapi.club.dto.ClubSearchResponse;
import dev.kelvyn.bluelockapi.club.dto.ClubUpdateRequest;
import dev.kelvyn.bluelockapi.club.dto.ClubUpdateResponse;
import dev.kelvyn.bluelockapi.club.model.ClubEntity;
import dev.kelvyn.bluelockapi.club.repository.ClubRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClubService {

    private final ClubRepository clubRepository;
    private final ChampionshipRepository championshipRepository;

    public ClubSearchResponse search(ClubSearchRequest request) {
        ClubEntity club = clubRepository.findById(request.getId()).orElseThrow();

        return ClubSearchResponse.builder()
                .id(club.getId())
                .name(club.getName())
                .stadium(club.getStadium())
                .foundationDate(club.getFoundationDate())
                .revenue(club.getRevenue())
                .expenses(club.getExpenses())
                .overall(club.getOverall())
                .points(club.getPoints())
                .matches(club.getMatches())
                .victories(club.getVictories())
                .draws(club.getDraws())
                .losses(club.getLosses())
                .championshipId(club.getChampionship() == null ? null : club.getChampionship().getId())
                .build();
    }

    public ClubCreateResponse create(ClubCreateRequest request) {
        ClubEntity club = new ClubEntity();
        club.setName(request.getName());
        club.setStadium(request.getStadium());
        club.setFoundationDate(request.getFoundationDate());
        club.setRevenue(request.getRevenue());
        club.setExpenses(request.getExpenses());
        club.setOverall(request.getOverall());
        club.setPoints(request.getPoints());
        club.setMatches(request.getMatches());
        club.setVictories(request.getVictories());
        club.setDraws(request.getDraws());
        club.setLosses(request.getLosses());
        club.setChampionship(request.getChampionshipId() == null
                ? null
                : championshipRepository.findById(request.getChampionshipId()).orElseThrow());

        club = clubRepository.save(club);

        return ClubCreateResponse.builder()
                .id(club.getId())
                .name(club.getName())
                .stadium(club.getStadium())
                .foundationDate(club.getFoundationDate())
                .revenue(club.getRevenue())
                .expenses(club.getExpenses())
                .overall(club.getOverall())
                .points(club.getPoints())
                .matches(club.getMatches())
                .victories(club.getVictories())
                .draws(club.getDraws())
                .losses(club.getLosses())
                .championshipId(club.getChampionship() == null ? null : club.getChampionship().getId())
                .build();
    }

    public ClubUpdateResponse update(Long id, ClubUpdateRequest request) {
        ClubEntity club = clubRepository.findById(id).orElseThrow();
        if (request.getName() != null) club.setName(request.getName());
        if (request.getStadium() != null) club.setStadium(request.getStadium());
        if (request.getRevenue() != null) club.setRevenue(request.getRevenue());
        if (request.getExpenses() != null) club.setExpenses(request.getExpenses());
        if (request.getOverall() != null) club.setOverall(request.getOverall());
        if (request.getPoints() != null) club.setPoints(request.getPoints());
        if (request.getMatches() != null) club.setMatches(request.getMatches());
        if (request.getVictories() != null) club.setVictories(request.getVictories());
        if (request.getDraws() != null) club.setDraws(request.getDraws());
        if (request.getLosses() != null) club.setLosses(request.getLosses());
        club.setChampionship(request.getChampionshipId() == null
                ? null
                : championshipRepository.findById(request.getChampionshipId()).orElseThrow());

        club = clubRepository.save(club);

        return ClubUpdateResponse.builder()
                .id(club.getId())
                .name(club.getName())
                .stadium(club.getStadium())
                .foundationDate(club.getFoundationDate())
                .revenue(club.getRevenue())
                .expenses(club.getExpenses())
                .overall(club.getOverall())
                .points(club.getPoints())
                .matches(club.getMatches())
                .victories(club.getVictories())
                .draws(club.getDraws())
                .losses(club.getLosses())
                .championshipId(club.getChampionship() == null ? null : club.getChampionship().getId())
                .build();
    }

    public ClubDeleteResponse delete(ClubDeleteRequest request) {
        ClubEntity club = clubRepository.findById(request.getId()).orElseThrow();
        clubRepository.delete(club);

        return ClubDeleteResponse.builder()
                .id(club.getId())
                .message(club.getName() + " com o ID " + club.getId() + " foi deletado com sucesso")
                .build();
    }
}
