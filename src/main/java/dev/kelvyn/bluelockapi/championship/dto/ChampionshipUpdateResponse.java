package dev.kelvyn.bluelockapi.championship.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChampionshipUpdateResponse {
    private Long id;
    private String name;
    private String description;
    private String yearEdition;
    private String countryCode;
}
