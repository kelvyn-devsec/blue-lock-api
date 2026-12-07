package dev.kelvyn.bluelockapi.club.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import dev.kelvyn.bluelockapi.championship.model.ChampionshipEntity;
import dev.kelvyn.bluelockapi.manager.model.ManagerEntity;
import dev.kelvyn.bluelockapi.player.model.PlayerEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.*;

@Entity
@Getter 
@Setter 
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@AllArgsConstructor
public class ClubEntity{
    @Id 
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @EqualsAndHashCode.Include
    private Long id;
    
    //Information
    private String name;
    private String stadium;
    @Column(name = "foundation_date", updatable = false)
    private LocalDate foundationDate;

    //Finances
    private BigDecimal revenue;
    private BigDecimal expenses;

    //Simulation
    private Integer overall;

    private Integer points;
    private Integer matches;
    private Integer victories;
    private Integer draws;
    private Integer losses;

    @OneToOne(mappedBy = "club", fetch = FetchType.LAZY)
    private ManagerEntity manager;

    @OneToMany(mappedBy = "club", fetch = FetchType.LAZY)
    private Set<PlayerEntity> players = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "championship_id")
    private ChampionshipEntity championship;
}