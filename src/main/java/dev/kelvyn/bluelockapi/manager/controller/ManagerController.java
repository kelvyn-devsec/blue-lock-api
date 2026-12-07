package dev.kelvyn.bluelockapi.manager.controller;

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

import dev.kelvyn.bluelockapi.manager.dto.ManagerCreateRequest;
import dev.kelvyn.bluelockapi.manager.dto.ManagerCreateResponse;
import dev.kelvyn.bluelockapi.manager.dto.ManagerDeleteRequest;
import dev.kelvyn.bluelockapi.manager.dto.ManagerDeleteResponse;
import dev.kelvyn.bluelockapi.manager.dto.ManagerSearchRequest;
import dev.kelvyn.bluelockapi.manager.dto.ManagerSearchResponse;
import dev.kelvyn.bluelockapi.manager.dto.ManagerUpdateRequest;
import dev.kelvyn.bluelockapi.manager.dto.ManagerUpdateResponse;
import dev.kelvyn.bluelockapi.manager.service.ManagerService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/manager")
@RequiredArgsConstructor
public class ManagerController {

    private final ManagerService managerService;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ManagerSearchResponse get(@PathVariable Long id) {
        ManagerSearchRequest request = ManagerSearchRequest.builder()
                .id(id)
                .build();
        return managerService.search(request);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ManagerCreateResponse create(@RequestBody ManagerCreateRequest request) {
        return managerService.create(request);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ManagerUpdateResponse update(@PathVariable Long id, @RequestBody ManagerUpdateRequest request) {
        return managerService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ManagerDeleteResponse delete(@PathVariable Long id) {
        ManagerDeleteRequest request = ManagerDeleteRequest.builder()
                .id(id)
                .build();
        return managerService.delete(request);
    }
}
