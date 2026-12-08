package dev.kelvyn.bluelockapi.manager.model;

import java.math.BigDecimal;

import dev.kelvyn.bluelockapi.club.model.ClubEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.*;

@Entity
@Getter 
@Setter
@NoArgsConstructor 
@AllArgsConstructor 
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
public class ManagerEntity {

    @Id 
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @EqualsAndHashCode.Include
    private Long id;

    private String name;
    @Column(length = 2, nullable = false)
    private String nationality;
    private Integer age;
    private BigDecimal salary;
    private BigDecimal overral;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "club_id", unique = true)
    private ClubEntity club;
}