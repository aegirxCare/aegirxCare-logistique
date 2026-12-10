package com.aegirxcare.aegirxcarelogistique.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/logistique")
public class LogistiqueController {

    public record LogistiqueStatusResponse(String service, String status) {}

    public record LogistiqueHealthResponse(String status, String service) {}

    @GetMapping({"", "/"})
    public LogistiqueStatusResponse getStatus() {
        return new LogistiqueStatusResponse("logistique", "ready");
    }

    @GetMapping("/health")
    public LogistiqueHealthResponse getHealth() {
        return new LogistiqueHealthResponse("UP", "logistique");
    }
}