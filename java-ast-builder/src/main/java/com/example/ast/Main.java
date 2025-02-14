package com.example.ast;

import com.example.ast.extractor.ASTExtractor;
import com.example.ast.diff_generator.ASTDiffGenerator;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java -jar java-ast-transformer.jar <original-dir> <modified-dir> <output-file>");
            return;
        }

        String originalDir = args[0];
        String modifiedDir = args[1];
        String outputFilePath = args[2];

        try {
            Map<String, Map<String, String>> originalMethods = ASTExtractor.extractMethodsFromDirectory(originalDir);
            Map<String, Map<String, String>> modifiedMethods = ASTExtractor.extractMethodsFromDirectory(modifiedDir);

            JSONObject changes = ASTDiffGenerator.detectChanges(originalMethods, modifiedMethods);
            System.out.println("Compressed AST Context for LLM:\n" + changes.toString(2));
            ASTDiffGenerator.writeDiffToFile(changes, outputFilePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
