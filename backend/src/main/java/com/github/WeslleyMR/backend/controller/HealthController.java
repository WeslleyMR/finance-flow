package com.github.WeslleyMR.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController //Indica que a classe é HTTP e recebe dados
@RequestMapping("/api/health") //Rota da requisição
public class HealthController {
    @GetMapping
    public Map<String, String> health(){
        return Map.of("status", "UP", "application", "FinanceFlow API"); //Separa dados chave-valor
    }
}
