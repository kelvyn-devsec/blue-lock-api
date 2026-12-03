package dev.kelvyn.bluelockapi.dto.player;

import java.math.BigDecimal;

import dev.kelvyn.bluelockapi.enums.PlayerPosition;
import lombok.*;

@Getter 
@Setter 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class PlayerCreateResponse {
    private Long id;
    private String name;
    private String nationality;
    private Integer age;
    private BigDecimal height;
    private PlayerPosition playerPosition;
    private Integer overall;
}
