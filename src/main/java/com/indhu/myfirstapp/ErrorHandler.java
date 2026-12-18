package com.indhu.myfirstapp;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// ============================================================
//  ERROR ANSWERS
//  When something goes wrong, the server answers with a small
//  JSON message like { "error": "..." } instead of a long,
//  confusing error page.
// ============================================================
@RestControllerAdvice
public class ErrorHandler {

    private static final Logger log = LoggerFactory.getLogger(ErrorHandler.class);

    // The request body was missing or was not valid JSON.
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleBadJson(HttpMessageNotReadableException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Please send JSON like { \"name\": \"Indhu\" }."));
    }

    // Every other problem ends up here.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleEverythingElse(Exception ex) {
        // Spring's own errors (wrong address, wrong method...) already know
        // their status code, for example 404 or 405. Keep that code.
        if (ex instanceof ErrorResponse springError) {
            HttpStatusCode status = springError.getStatusCode();
            return ResponseEntity.status(status).body(Map.of("error", "Request not accepted."));
        }

        // Anything unexpected: write the details to the server log (visible
        // in Render's "Logs" tab) and answer with "500 Internal Server Error".
        log.error("Unexpected server error", ex);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", "Something went wrong on the server."));
    }
}
