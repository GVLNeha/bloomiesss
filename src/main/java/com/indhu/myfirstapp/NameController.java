package com.indhu.myfirstapp;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// ============================================================
//  THE NAME ENDPOINTS
//    POST /api/name  -> stores the name sent by the web page
//    GET  /api/name  -> returns the stored name
// ============================================================
@RestController
@RequestMapping("/api/name")
public class NameController {

    // The name is kept here, in the server's memory (no database).
    // It is forgotten whenever the server restarts.
    // "volatile" makes it safe when several requests arrive at once.
    private volatile String storedName = "";

    // POST /api/name
    // Receives JSON like { "name": "Indhu" } and stores the name.
    @PostMapping
    public ResponseEntity<?> saveName(@RequestBody NameData data) {
        // Remove spaces at the start and end. A missing name counts as empty.
        String name = data.getName() == null ? "" : data.getName().trim();

        // An empty name is refused with a "400 Bad Request" answer.
        if (name.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Please send a name. It cannot be empty."));
        }

        storedName = name;
        return ResponseEntity.ok(new NameData(storedName));
    }

    // GET /api/name
    // Answers with JSON like { "name": "Indhu" }.
    @GetMapping
    public ResponseEntity<?> getName() {
        // Nothing stored yet: answer with "404 Not Found".
        if (storedName.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "No name has been stored yet."));
        }

        return ResponseEntity.ok(new NameData(storedName));
    }
}
