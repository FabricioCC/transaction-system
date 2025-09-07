package com.fabriciodev.authorizerapp.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authorize")
public class AuthorizationController {

    @PostMapping
    public ResponseEntity<Map<String, Object>> authorize(@RequestBody Map<String, Object> request) {
        boolean approved = Math.random() > 0.5;

        Map<String, Object> response = new HashMap<>();
        response.put("approved", approved);
        response.put("reason", approved ? null : "Saldo insuficiente");

        return ResponseEntity.ok(response);
    }
    
}
