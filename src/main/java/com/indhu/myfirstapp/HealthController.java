package com.indhu.myfirstapp;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// ============================================================
//  THE HEALTH CHECK
//  GET /health answers { "status": "ok" } when the server is running.
//  Open it in a browser to check the server is awake. Render also
//  uses it to know the server started correctly.
// ============================================================
@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }
}
