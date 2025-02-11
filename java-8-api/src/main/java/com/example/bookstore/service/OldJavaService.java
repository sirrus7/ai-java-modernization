package com.example.bookstore.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.example.bookstore.utility.AlphanumericRandomGenerator;
import com.example.bookstore.utility.SymbolLetterRandomGenerator;
import com.example.bookstore.utility.ExampleOldJavaBasics;
import com.example.bookstore.utility.UnsafeOldJava;

@Service
@RequiredArgsConstructor
public class OldJavaService {
    private final AlphanumericRandomGenerator alphaNumGen;
    private final SymbolLetterRandomGenerator alphaSymGen;
    private final ExampleOldJavaBasics oldJavaBasics;
    private final UnsafeOldJava sharedOldJava;

    public String generateAlphanumericString(int length) {
        return this.alphaNumGen.generateRandomString(length);
    }

    public String generateSymbolLetterString(int length) {
        return this.alphaSymGen.generateRandomString(length);
    }

    public String doOldJavaBasics() {
        this.oldJavaBasics.Divide();
        return "divide";
    }

    public String doUnsafe() throws Exception {
        this.sharedOldJava.UnsafeAccess();
        return "bad";
    }
}