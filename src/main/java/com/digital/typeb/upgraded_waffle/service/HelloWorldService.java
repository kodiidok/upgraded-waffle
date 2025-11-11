package com.digital.typeb.upgraded_waffle.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.digital.typeb.upgraded_waffle.model.ResponseError;
import com.digital.typeb.upgraded_waffle.model.ResponseMessage;
import com.digital.typeb.upgraded_waffle.util.StringHandler;

// Service class to handle the greeting logic
public class HelloWorldService {
    public ResponseEntity<Object> greeting(String name) {
        // --- Check the first letter ---
        if (name == null || name.isEmpty()) {
            // Handle empty name
            ResponseError responseError = new ResponseError("Invalid Input");

            // Return the error with the specified HTTP status (400 BAD REQUEST)
            return new ResponseEntity<>(responseError, HttpStatus.BAD_REQUEST);
        }

        // Get the first character and convert it to uppercase for easy comparison
        char firstChar = Character.toUpperCase(name.charAt(0));

        System.out.println("Name: " + name);
        System.out.println("First character: " + firstChar);

        // Check if the character is in the range A to M (inclusive)
        if (firstChar >= 'A' && firstChar <= 'M') {

            // --- Logic for A-M match ---

            // Create the required JSON body object
            ResponseMessage responseBody = new ResponseMessage("Hello " + StringHandler.capitalizeFirstLetterLowerRest(name));

            // Return the body with the specified HTTP status (200 OK)
            return new ResponseEntity<>(responseBody, HttpStatus.OK);

        } else {

            // --- Logic for second half (N-Z) ---
            ResponseError responseError = new ResponseError("Invalid Input");

            // Return the error with the specified HTTP status (400 BAD REQUEST)
            return new ResponseEntity<>(responseError, HttpStatus.BAD_REQUEST);
        }
    }
}
