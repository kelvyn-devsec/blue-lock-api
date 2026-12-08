package dev.kelvyn.bluelockapi.manager.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ManagerSearchResponse {
    private Long id;
    private String name;
    private String nationality;
    private Integer age;
    private BigDecimal salary;
    private BigDecimal overall;
    private Long clubId;
}
