package com.aisprint.petclinic.web;

import com.aisprint.petclinic.web.dto.WelcomeResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * BFF endpoint to verify that the frontend can reach the backend.
 * No authentication required (for AISprint training).
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class WelcomeController {

    public static final String WELCOME_MESSAGE = "Welcome to PetClinic BFF - Backend is reachable";

    @GetMapping("/welcome")
    public ResponseEntity<WelcomeResponse> welcome() {
        return ResponseEntity.ok(new WelcomeResponse(WELCOME_MESSAGE));
    }
}
