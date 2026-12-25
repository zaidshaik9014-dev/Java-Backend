package com.zaid.moviebooking.exception;

public class ShowAlreadyStartedException extends RuntimeException {

    public ShowAlreadyStartedException(String message) {
        super(message);
    }
}