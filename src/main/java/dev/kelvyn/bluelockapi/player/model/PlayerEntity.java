
package dev.kelvyn.bluelockapi.player.model;

import java.math.BigDecimal;

import dev.kelvyn.bluelockapi.club.model.ClubEntity;
import dev.kelvyn.bluelockapi.player.enums.PlayerPosition;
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
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "players")
@Getter 
@Setter 
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
public class PlayerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @EqualsAndHashCode.Include
    private Long id;

    private String name;

    @Column(length = 2, nullable = false)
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
    private Integer physical;
    private Integer defence;
    private Integer pass;
    private Integer dribble;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "club_id")
    private ClubEntity club;
}