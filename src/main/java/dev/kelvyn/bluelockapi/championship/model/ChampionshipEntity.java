package dev.kelvyn.bluelockapi.championship.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import dev.kelvyn.bluelockapi.club.model.ClubEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChampionshipEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(nullable = false)
    private String name;
    private String description;

    @Column(nullable = false, name = "year_edition")
    private LocalDate yearEdition;

    // REVISAR ESSE ATRIBUTO PARA USAR ALGO MAIS DEFINIDO
    @Column(name = "country_code", nullable = false, length = 2)
    private String countryCode;

    @OneToMany(mappedBy = "championship", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<ClubEntity> club = new HashSet<>();
}