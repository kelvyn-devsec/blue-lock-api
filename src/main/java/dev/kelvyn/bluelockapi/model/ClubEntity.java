package dev.kelvyn.bluelockapi.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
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

    @OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST}, fetch = FetchType.LAZY, mappedBy = "club")
    private ManagerEntity manager;

    @OneToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, }, mappedBy = "club", fetch = FetchType.LAZY)
    private Set<PlayerEntity> players = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "championship_id")
    private Championship championship;
}