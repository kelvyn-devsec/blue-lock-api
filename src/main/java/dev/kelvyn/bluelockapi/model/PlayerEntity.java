
package dev.kelvyn.bluelockapi.model;

import java.math.BigDecimal;

import dev.kelvyn.bluelockapi.enums.PlayerPosition;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@Getter 
@Setter 
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class PlayerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @EqualsAndHashCode.Include
    private Long id;

    private String name;
    private String nationality;
    private Integer age;
    private BigDecimal height;
    @Enumerated(EnumType.STRING)
    @Column(name = "player_position")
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

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    @JoinColumn(name = "club_id")
    private ClubEntity club;
}