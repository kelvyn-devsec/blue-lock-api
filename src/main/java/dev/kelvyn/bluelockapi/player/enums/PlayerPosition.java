package dev.kelvyn.bluelockapi.player.enums;

import java.math.BigDecimal;
import lombok.Getter;

@Getter
public enum PlayerPosition {
    //ATTACKERS
    // Ordem dos pesos: shoot, acceleration, velocity, physical, defence, pass, dribble
    CENTER_FORWARD(
        "Center Forward",
        "ATTACK",
        new BigDecimal("0.30"),
        new BigDecimal("0.12"),
        new BigDecimal("0.13"),
        new BigDecimal("0.18"),
        new BigDecimal("0.03"),
        new BigDecimal("0.10"),
        new BigDecimal("0.14")
    ),
    SECOND_STRIKER(
        "Second Striker",
        "ATTACK",
        new BigDecimal("0.23"),
        new BigDecimal("0.15"),
        new BigDecimal("0.15"),
        new BigDecimal("0.10"),
        new BigDecimal("0.04"),
        new BigDecimal("0.16"),
        new BigDecimal("0.17")
    ),
    FALSE_9(
        "False 9",
        "ATTACK",
        new BigDecimal("0.19"),
        new BigDecimal("0.12"),
        new BigDecimal("0.11"),
        new BigDecimal("0.11"),
        new BigDecimal("0.06"),
        new BigDecimal("0.23"),
        new BigDecimal("0.18")
    ),
    LEFT_WINGER(
        "Left Winger",
        "ATTACK",
        new BigDecimal("0.15"),
        new BigDecimal("0.19"),
        new BigDecimal("0.20"),
        new BigDecimal("0.08"),
        new BigDecimal("0.03"),
        new BigDecimal("0.12"),
        new BigDecimal("0.23")
    ),
    RIGHT_WINGER(
        "Right Winger",
        "ATTACK",
        new BigDecimal("0.14"),
        new BigDecimal("0.20"),
        new BigDecimal("0.19"),
        new BigDecimal("0.08"),
        new BigDecimal("0.03"),
        new BigDecimal("0.13"),
        new BigDecimal("0.23")
    ),

    //MIDFIELD
    ATTACKING_MIDFIELDER(
        "Attacking Midfielder",
        "MIDFIELD",
        new BigDecimal("0.18"),
        new BigDecimal("0.13"),
        new BigDecimal("0.12"),
        new BigDecimal("0.09"),
        new BigDecimal("0.06"),
        new BigDecimal("0.24"),
        new BigDecimal("0.18")
    ),
    CENTRAL_MIDFIELDER(
        "Central Midfielder",
        "MIDFIELD",
        new BigDecimal("0.11"),
        new BigDecimal("0.11"),
        new BigDecimal("0.12"),
        new BigDecimal("0.15"),
        new BigDecimal("0.14"),
        new BigDecimal("0.23"),
        new BigDecimal("0.14")
    ),
    LEFT_MIDFIELDER(
        "Left Midfielder",
        "MIDFIELD",
        new BigDecimal("0.10"),
        new BigDecimal("0.17"),
        new BigDecimal("0.18"),
        new BigDecimal("0.11"),
        new BigDecimal("0.10"),
        new BigDecimal("0.18"),
        new BigDecimal("0.16")
    ),
    RIGHT_MIDFIELDER(
        "Right Midfielder",
        "MIDFIELD",
        new BigDecimal("0.10"),
        new BigDecimal("0.18"),
        new BigDecimal("0.17"),
        new BigDecimal("0.11"),
        new BigDecimal("0.10"),
        new BigDecimal("0.19"),
        new BigDecimal("0.15")
    ),
    DEFENSIVE_MIDFIELDER(
        "Defensive Midfielder",
        "MIDFIELD",
        new BigDecimal("0.06"),
        new BigDecimal("0.10"),
        new BigDecimal("0.10"),
        new BigDecimal("0.19"),
        new BigDecimal("0.24"),
        new BigDecimal("0.21"),
        new BigDecimal("0.10")
    ),

    //DEFENSE
    RIGHT_WING_BACK(
        "Right Wing-Back",
        "DEFENSE",
        new BigDecimal("0.08"),
        new BigDecimal("0.19"),
        new BigDecimal("0.20"),
        new BigDecimal("0.14"),
        new BigDecimal("0.15"),
        new BigDecimal("0.13"),
        new BigDecimal("0.11")
    ),
    LEFT_WING_BACK(
        "Left Wing-Back",
        "DEFENSE",
        new BigDecimal("0.08"),
        new BigDecimal("0.20"),
        new BigDecimal("0.19"),
        new BigDecimal("0.14"),
        new BigDecimal("0.15"),
        new BigDecimal("0.12"),
        new BigDecimal("0.12")
    ),
    SWEEPER(
        "Sweeper",
        "DEFENSE",
        new BigDecimal("0.03"),
        new BigDecimal("0.13"),
        new BigDecimal("0.14"),
        new BigDecimal("0.16"),
        new BigDecimal("0.28"),
        new BigDecimal("0.19"),
        new BigDecimal("0.07")
    ),
    RIGHT_BACK(
        "Right Back",
        "DEFENSE",
        new BigDecimal("0.04"),
        new BigDecimal("0.18"),
        new BigDecimal("0.18"),
        new BigDecimal("0.16"),
        new BigDecimal("0.23"),
        new BigDecimal("0.13"),
        new BigDecimal("0.08")
    ),
    LEFT_BACK(
        "Left Back",
        "DEFENSE",
        new BigDecimal("0.04"),
        new BigDecimal("0.18"),
        new BigDecimal("0.17"),
        new BigDecimal("0.17"),
        new BigDecimal("0.23"),
        new BigDecimal("0.13"),
        new BigDecimal("0.08")
    ),
    CENTER_BACK(
        "Center Back",
        "DEFENSE",
        new BigDecimal("0.02"),
        new BigDecimal("0.11"),
        new BigDecimal("0.13"),
        new BigDecimal("0.24"),
        new BigDecimal("0.34"),
        new BigDecimal("0.12"),
        new BigDecimal("0.04")
    ),
    GOALKEEPER(
        "Goalkeeper",
        "DEFENSE",
        new BigDecimal("0.02"),
        new BigDecimal("0.11"),
        new BigDecimal("0.09"),
        new BigDecimal("0.26"),
        new BigDecimal("0.38"),
        new BigDecimal("0.10"),
        new BigDecimal("0.04")
    );

    private final String label;
    private final String sector;
    private final BigDecimal shoot;
    private final BigDecimal acceleration;
    private final BigDecimal velocity;
    private final BigDecimal physical;
    private final BigDecimal defence;
    private final BigDecimal pass;
    private final BigDecimal dribble;

    PlayerPosition(
        String label,
        String sector,
        BigDecimal shoot,
        BigDecimal acceleration,
        BigDecimal velocity,
        BigDecimal physical,
        BigDecimal defence,
        BigDecimal pass,
        BigDecimal dribble
    ) {
        this.label = label;
        this.sector = sector;
        this.shoot = shoot;
        this.acceleration = acceleration;
        this.velocity = velocity;
        this.physical = physical;
        this.defence = defence;
        this.pass = pass;
        this.dribble = dribble;
    }
}