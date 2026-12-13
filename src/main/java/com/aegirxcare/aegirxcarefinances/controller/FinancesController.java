package com.aegirxcare.aegirxcarefinances.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/finances")
public class FinancesController {

    public record FinancesStatusResponse(String service, String status) {}

    public record FinancesHealthResponse(String status, String service) {}

    @GetMapping({"", "/"})
    public FinancesStatusResponse getStatus() {
        return new FinancesStatusResponse("finances", "ready");
    }

    @GetMapping("/health")
    public FinancesHealthResponse getHealth() {
        return new FinancesHealthResponse("UP", "finances");
    }
}