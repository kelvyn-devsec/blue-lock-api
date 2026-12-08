package dev.kelvyn.bluelockapi.player.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import dev.kelvyn.bluelockapi.player.dto.PlayerCreateRequest;
import dev.kelvyn.bluelockapi.player.dto.PlayerCreateResponse;
import dev.kelvyn.bluelockapi.player.dto.PlayerUpdateRequest;
import dev.kelvyn.bluelockapi.player.model.PlayerEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PlayerMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "club", ignore = true)
    void updateEntity(PlayerUpdateRequest request, @MappingTarget PlayerEntity entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "club", ignore = true)
    PlayerEntity requestCreateEntity(PlayerCreateRequest request );

    @Mapping(target = "clubId", source = "club.id")
    PlayerCreateResponse responseCreateEntity(PlayerEntity playerEntity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    PlayerCreateResponse responseCreateRequestCreate(PlayerCreateRequest request);
}