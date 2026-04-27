package com.placement.exception;

public class ResourceNotFoundException extends PlacementException {
    public ResourceNotFoundException(String resource, String id) {
        super(resource + " not found with id: " + id, "NOT_FOUND");
    }
    public ResourceNotFoundException(String message) {
        super(message, "NOT_FOUND");
    }
}
