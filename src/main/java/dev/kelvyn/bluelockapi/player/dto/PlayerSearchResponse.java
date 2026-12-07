package dev.kelvyn.bluelockapi.player.dto;

import java.math.BigDecimal;

import dev.kelvyn.bluelockapi.player.enums.PlayerPosition;
import lombok.*;

@Getter 
@Setter 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class PlayerSearchResponse {
    private Long id;
    private String name;
    private String nationality;
    private Integer age;
    private BigDecimal height;
    private PlayerPosition playerPosition;
    private BigDecimal salary;
    private Boolean retiree;

    private Integer overall;
    private Integer shoot;
    private Integer acceleration;
    private Integer velocity;
    private Integer agility;
    private Integer defence;
    private Integer pass;
    private Integer dribble;
    private String clubName;
}

