package org.example.touristmanagementapi.exceptions;

public class TouristNotFoundException extends RuntimeException {
    public TouristNotFoundException(String msg) {
        super(msg);
    }
}
