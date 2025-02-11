package com.example.bookstore.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.bookstore.service.OldJavaService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/old-java")
@RequiredArgsConstructor
public class OldJavaController {
    private final OldJavaService oldJavaService;

    @GetMapping("/alphanumeric")
    public String generateAlphanumericString(
        @RequestParam(defaultValue = "10") int length
    ) {
        return oldJavaService.generateAlphanumericString(length);
    }

    @GetMapping("/alphasymbol")
    public String generateSymbolLetterString(
        @RequestParam(defaultValue = "10") int length
    ) {
        return oldJavaService.generateSymbolLetterString(length);
    }

    @GetMapping("/old-math")
    public String doOldJavaMath(
    ) {
        return oldJavaService.doOldJavaBasics();
    }

    @GetMapping("/unsafe")
    public String doUnsafe(
    ) {
        return oldJavaService.doOldJavaBasics();
    }
}