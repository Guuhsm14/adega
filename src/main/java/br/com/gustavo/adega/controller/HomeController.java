package br.com.gustavo.adega.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String bemVindo() {
        return "Bem vindo a nossa adega!";
    }
}