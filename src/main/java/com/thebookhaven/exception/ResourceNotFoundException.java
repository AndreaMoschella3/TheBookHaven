package com.thebookhaven.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String messaggio) {
        super(messaggio);
    }

}
