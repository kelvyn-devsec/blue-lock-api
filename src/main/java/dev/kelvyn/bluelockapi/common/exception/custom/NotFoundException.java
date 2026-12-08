package dev.kelvyn.bluelockapi.common.exception.custom;


public class NotFoundException extends RuntimeException {
    NotFoundException(String message){
        super(message);
    }
}
