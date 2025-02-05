package com.example.bookstore.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.bookstore.utility.AlphanumericRandomGenerator;
import com.example.bookstore.utility.SymbolLetterRandomGenerator;

@Service
@RequiredArgsConstructor
public class RandomStringService {
    private final AlphanumericRandomGenerator alphaNumGen;
    private final SymbolLetterRandomGenerator alphaSymGen;

    public RandomStringService(AlphanumericRandomGenerator alphaNumGen, SymbolLetterRandomGenerator alphaSymGen) {
        this.alphaNumGen = alphaNumGen;
        this.alphaSymGen = alphaSymGen;
    }

    public String generateAlphanumericString(int length) {
        return this.alphaNumGen.generateRandomString(length);
    }

    public String generateSymbolLetterString(int length) {
        return this.alphaSymGen.generateRandomString(length);
    }
}