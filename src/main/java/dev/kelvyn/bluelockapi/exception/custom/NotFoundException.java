package dev.kelvyn.bluelockapi.exception.custom;


public class NotFoundException extends RuntimeException {
    NotFoundException(String message){
        super(message);
    }
}
