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
public class ClubCreateRequest {
    private String name;
    private LocalDate foundationDate;

    private Integer overral;

    private Integer pontos;
    private Integer partidas;
    private Integer derrotas;
    private Integer vitorias;
    private Integer empates;
    private Integer golsMarcados;
    private Integer golsSofridos;
    private Integer saldoGols;


    @Builder.Default
    private Set<Long> playersIds = new HashSet<>();
    private Long campeonatoId;
}
