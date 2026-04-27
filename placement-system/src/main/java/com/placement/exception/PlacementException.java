package com.placement.exception;

public class PlacementException extends RuntimeException {
    private final String errorCode;

    public PlacementException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public PlacementException(String message) {
        super(message);
        this.errorCode = "PLACEMENT_ERROR";
    }

    public String getErrorCode() {
        return errorCode;
    }
}
