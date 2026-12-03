package dev.kelvyn.bluelockapi.dto.club;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClubUpdateRequest {
    private Long id;
    private String name;
    private LocalDate foundationDate;

    private Integer overral;

    private Integer pontos;
    private Integer partidas;
    private Integer vitorias;
    private Integer empates;
    private Integer derrotas;

    @Builder.Default
    private Set<Long> playersIds = new HashSet<>();
    private Long campeonatoId;
}
