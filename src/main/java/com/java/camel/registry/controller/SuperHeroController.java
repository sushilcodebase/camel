package com.java.camel.registry.controller;

import com.java.camel.registry.entity.SuperHero;
import com.java.camel.registry.repository.SuperHeroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/registry")
@RequiredArgsConstructor
public class SuperHeroController {

    private final SuperHeroRepository superHeroRepository;

    @GetMapping(value = "/superheroes", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    public ResponseEntity<List<SuperHero>> superHeroRegistryDetailsRetreival() {
        return ResponseEntity.status(HttpStatus.OK).body(superHeroRepository.findAll());
    }
}
