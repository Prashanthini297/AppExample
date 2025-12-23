package com.example.pgaccomodation.exception;

public class ResourceNotFoundException extends RuntimeException {
	public ResourceNotFoundException(String msg) {
        super(msg);
    }
}
