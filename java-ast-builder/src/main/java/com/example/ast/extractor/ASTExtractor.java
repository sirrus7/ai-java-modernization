package com.example.ast.extractor;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.lang.String;

public class ASTExtractor {

    /**
     * Extracts method signatures from all Java files in a directory.
     * @param directoryPath Path to the directory containing Java files.
     * @return A map of class names to their method signatures.
     */
    public static Map<String, Map<String, String>> extractMethodsFromDirectory(String directoryPath) throws IOException {
        Map<String, Map<String, String>> classMethodMap = new HashMap<>();
        List<File> javaFiles = getAllJavaFiles(new File(directoryPath));

        for (File file : javaFiles) {
            Map<String, String> methods = extractMethodSignatures(file);
            classMethodMap.put(file.getName(), methods);
        }

        return classMethodMap;
    }

    /**
     * Extracts method signatures from a single Java file.
     * @param file Java file to parse.
     * @return A map of method names and their signatures.
     */
    public static Map<String, String> extractMethodSignatures(File file) throws IOException {
        CompilationUnit cu = StaticJavaParser.parse(file);
        Map<String, String> methodSignatures = new HashMap<>();

        cu.findAll(MethodDeclaration.class).forEach(method -> {
            String methodName = method.getNameAsString();
            String signature = method.getDeclarationAsString();
            methodSignatures.put(methodName, signature);
        });

        return methodSignatures;
    }

    /**
     * Recursively retrieves all Java files in a directory.
     * @param dir Directory to search.
     * @return List of Java files.
     */
    private static List<File> getAllJavaFiles(File dir) {
        List<File> javaFiles = new ArrayList<>();
        if (!dir.exists()) return javaFiles;

        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    javaFiles.addAll(getAllJavaFiles(file));
                } else if (file.getName().endsWith(".java")) {
                    javaFiles.add(file);
                }
            }
        }

        return javaFiles;
    }
}

