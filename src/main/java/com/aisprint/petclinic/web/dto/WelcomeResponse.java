package com.aisprint.petclinic.web.dto;

/**
 * BFF welcome endpoint response. Used to verify frontend-backend connectivity.
 */
public record WelcomeResponse(String message) {
}
