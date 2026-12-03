package dev.kelvyn.bluelockapi.exception.response;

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
