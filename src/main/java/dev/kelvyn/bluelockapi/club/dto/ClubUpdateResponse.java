package dev.kelvyn.bluelockapi.club.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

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
public class ClubUpdateResponse {
    private Long id;
    private String name;
    private String stadium;
    private LocalDate foundationDate;
    private BigDecimal revenue;
    private BigDecimal expenses;
    private Integer overall;
    private Integer points;
    private Integer matches;
    private Integer victories;
    private Integer draws;
    private Integer losses;
    private Long championshipId;
}
