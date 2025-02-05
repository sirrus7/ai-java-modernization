package com.example.bookstore.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.bookstore.service.RandomStringService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/random")
@RequiredArgsConstructor
public class RandomStringController {
    private final RandomStringService randomStringService;

    public RandomStringController(RandomStringService randomStringService) {
        this.randomStringService = randomStringService;
    }

    @GetMapping("/alphanumeric")
    public String generateAlphanumericString(
        @RequestParam(defaultValue = "10") int length
    ) {
        return randomStringService.generateAlphanumericString(length);
    }

    @GetMapping("/alphasymbol")
    public String generateSymbolLetterString(
        @RequestParam(defaultValue = "10") int length
    ) {
        return randomStringService.generateSymbolLetterString(length);
    }
}