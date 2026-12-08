package dev.kelvyn.bluelockapi.manager.service;

import org.springframework.stereotype.Service;

import dev.kelvyn.bluelockapi.club.model.ClubEntity;
import dev.kelvyn.bluelockapi.club.repository.ClubRepository;
import dev.kelvyn.bluelockapi.manager.dto.ManagerCreateRequest;
import dev.kelvyn.bluelockapi.manager.dto.ManagerCreateResponse;
import dev.kelvyn.bluelockapi.manager.dto.ManagerDeleteRequest;
import dev.kelvyn.bluelockapi.manager.dto.ManagerDeleteResponse;
import dev.kelvyn.bluelockapi.manager.dto.ManagerSearchRequest;
import dev.kelvyn.bluelockapi.manager.dto.ManagerSearchResponse;
import dev.kelvyn.bluelockapi.manager.dto.ManagerUpdateRequest;
import dev.kelvyn.bluelockapi.manager.dto.ManagerUpdateResponse;
import dev.kelvyn.bluelockapi.manager.model.ManagerEntity;
import dev.kelvyn.bluelockapi.manager.repository.ManagerRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ManagerService {

    private final ManagerRepository managerRepository;
    private final ClubRepository clubRepository;

    public ManagerSearchResponse search(ManagerSearchRequest request) {
        ManagerEntity manager = managerRepository.findById(request.getId()).orElseThrow();

        return ManagerSearchResponse.builder()
                .id(manager.getId())
                .name(manager.getName())
                .nationality(manager.getNationality())
                .age(manager.getAge())
                .salary(manager.getSalary())
                .overall(manager.getOverral())
                .clubId(manager.getClub() == null ? null : manager.getClub().getId())
                .build();
    }

    public ManagerCreateResponse create(ManagerCreateRequest request) {
        ClubEntity club = request.getClubId() == null
                ? null
                : clubRepository.findById(request.getClubId()).orElseThrow();

        ManagerEntity manager = ManagerEntity.builder()
                .name(request.getName())
                .nationality(request.getNationality())
                .age(request.getAge())
                .salary(request.getSalary())
                .overral(request.getOverall())
                .club(club)
                .build();

        manager = managerRepository.save(manager);

        return ManagerCreateResponse.builder()
                .id(manager.getId())
                .name(manager.getName())
                .nationality(manager.getNationality())
                .age(manager.getAge())
                .salary(manager.getSalary())
                .overall(manager.getOverral())
                .clubId(manager.getClub() == null ? null : manager.getClub().getId())
                .build();
    }

    public ManagerUpdateResponse update(Long id, ManagerUpdateRequest request) {

        ManagerEntity manager = managerRepository.findById(id).orElseThrow();

        if (request.getName() != null) manager.setName(request.getName());
        if (request.getNationality() != null) manager.setNationality(request.getNationality());
        if (request.getAge() != null) manager.setAge(request.getAge());
        if (request.getSalary() != null) manager.setSalary(request.getSalary());
        if (request.getOverall() != null) manager.setOverral(request.getOverall());

        ClubEntity club = request.getClubId() == null
                ? null
                : clubRepository.findById(request.getClubId()).orElseThrow();
        manager.setClub(club);
        
        manager = managerRepository.save(manager);

        return ManagerUpdateResponse.builder()
                .id(manager.getId())
                .name(manager.getName())
                .nationality(manager.getNationality())
                .age(manager.getAge())
                .salary(manager.getSalary())
                .overall(manager.getOverral())
                .clubId(manager.getClub() == null ? null : manager.getClub().getId())
                .build();
    }

    public ManagerDeleteResponse delete(ManagerDeleteRequest request) {
        ManagerEntity manager = managerRepository.findById(request.getId()).orElseThrow();
        managerRepository.delete(manager);

        return ManagerDeleteResponse.builder()
                .id(manager.getId())
                .message(manager.getName() + " com o ID " + manager.getId() + " foi deletado com sucesso")
                .build();
    }
}
