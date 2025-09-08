package com.fabriciodev.notificationapp.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notify")
public class NotificationController {

    @PostMapping
    public ResponseEntity<Map<String, Object>> notify(@RequestBody Map<String, Object> request) {
        System.out.println("Notificação enviada: " + request);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "true");

        return ResponseEntity.ok(response);
    }
}
