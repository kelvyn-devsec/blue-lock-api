package dev.kelvyn.bluelockapi.common.exception.response;

import lombok.*;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class NotFoundResponse {
    private String message;
    private Integer httpStatusCode;
}
