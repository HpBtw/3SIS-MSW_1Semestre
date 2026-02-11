package com.github.hpbtw.helloWorld.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class helloWorldController {
//    private String saudacao = "teste saudação";
//
//    @GetMapping
//    public ResponseEntity<String> getHello() { // Retorna um httpstatus 200 e renderiza o corpo da solicitação
////        return "Hello " + saudacao + " API RESTful";
//        String response = "Hello " + saudacao + " API RESTful";
//        return ResponseEntity.ok(response);
//    }
    @GetMapping
    public ResponseEntity<String> getHello(@RequestParam String saudacao) {
        String response = "Hello " + saudacao + " API RESTful";
        return ResponseEntity.ok(response);
    }

    // prompt GET insomnia = http://localhost:8080/hello?saudacao=Micro
}
