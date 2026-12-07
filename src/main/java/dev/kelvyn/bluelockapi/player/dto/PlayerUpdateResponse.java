package dev.kelvyn.bluelockapi.player.dto;

import java.math.BigDecimal;

import dev.kelvyn.bluelockapi.player.enums.PlayerPosition;
import lombok.*;

@Getter 
@Setter 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class PlayerUpdateResponse {
    private Long id;
    private String name;
    private String nationality;
    private Integer age;
    private BigDecimal height;
    private PlayerPosition playerPosition;
    private Integer overall;
}
