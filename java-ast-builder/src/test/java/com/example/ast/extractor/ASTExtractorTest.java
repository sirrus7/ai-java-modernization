package com.example.ast.extractor;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ASTExtractorTest {

    @Test
    void testExtractMethodSignatures() throws IOException, URISyntaxException {
        // Load TestClass.java from src/test/resources/
        File testFile = Paths.get(getClass().getClassLoader().getResource("TestClass.java").toURI()).toFile();
        Map<String, String> methods = ASTExtractor.extractMethodSignatures(testFile);

        // Verify extracted method signatures
        assertTrue(methods.containsKey("myMethod"));
        assertEquals("public void myMethod(int x)", methods.get("myMethod"));

        assertTrue(methods.containsKey("computeSum"));
        assertEquals("protected int computeSum(int a, int b)", methods.get("computeSum"));
    }

    @Test
    void testExtractMethodsFromResourcesDirectory() throws IOException, URISyntaxException {
        // Load all Java files from src/test/resources/
        File testDir = Paths.get(getClass().getClassLoader().getResource("").toURI()).toFile();
        Map<String, Map<String, String>> extractedMethods = ASTExtractor.extractMethodsFromDirectory(testDir.getAbsolutePath());

        // Ensure all test files are parsed
        assertTrue(extractedMethods.containsKey("TestClass.java"));
        assertTrue(extractedMethods.containsKey("TestClassB.java"));
        assertTrue(extractedMethods.containsKey("TestClassC.java"));

        // Validate TestClassB methods
        Map<String, String> methodsB = extractedMethods.get("TestClassB.java");
        assertTrue(methodsB.containsKey("callMyMethod"));
        assertEquals("public void callMyMethod()", methodsB.get("callMyMethod"));

        assertTrue(methodsB.containsKey("computeValue"));
        assertEquals("public int computeValue(int a, int b)", methodsB.get("computeValue"));

        // Validate TestClassC methods
        Map<String, String> methodsC = extractedMethods.get("TestClassC.java");
        assertTrue(methodsC.containsKey("execute"));
        assertEquals("public void execute()", methodsC.get("execute"));
    }
}
