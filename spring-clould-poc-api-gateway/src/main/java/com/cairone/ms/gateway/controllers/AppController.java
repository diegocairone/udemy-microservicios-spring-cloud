package com.cairone.ms.gateway.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AppController {

    @GetMapping("authorized")
    public Map<String, String> authorized(@RequestParam String code) {
        return Map.of("code", code);
    }

    @GetMapping("logout")
    public Map<String, String> logout() {
        return Map.of("logout", "ok");
    }
}
