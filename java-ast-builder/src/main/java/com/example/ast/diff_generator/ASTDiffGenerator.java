package com.example.ast.diff_generator;

import org.json.JSONObject;

import java.util.Map;
import java.util.Set;
import java.io.FileWriter;
import java.io.IOException;

public class ASTDiffGenerator {

    /**
     * Detects differences between two versions of extracted ASTs.
     * @param originalClasses Methods from the original directory.
     * @param modifiedClasses Methods from the modified directory.
     * @return A JSON object summarizing differences.
     */
    public static JSONObject detectChanges(Map<String, Map<String, String>> originalClasses,
                                           Map<String, Map<String, String>> modifiedClasses) {
        JSONObject changes = new JSONObject();

        for (String className : modifiedClasses.keySet()) {
            Map<String, String> modifiedMethods = modifiedClasses.get(className);
            Map<String, String> originalMethods = originalClasses.getOrDefault(className, Map.of());

            JSONObject classChanges = new JSONObject();
            for (String method : modifiedMethods.keySet()) {
                if (!originalMethods.containsKey(method)) {
                    classChanges.put(method, "added: " + modifiedMethods.get(method));
                } else if (!originalMethods.get(method).equals(modifiedMethods.get(method))) {
                    classChanges.put(method, "modified: " + modifiedMethods.get(method));
                }
            }

            for (String method : originalMethods.keySet()) {
                if (!modifiedMethods.containsKey(method)) {
                    classChanges.put(method, "removed");
                }
            }

            if (!classChanges.isEmpty()) {
                changes.put(className, classChanges);
            }
        }

        return changes;
    }

    /**
     * Writes the AST diff to a text file.
     * @param diff The JSON object containing AST differences.
     * @param outputFilePath The file path where the diff will be saved.
     */
    public static void writeDiffToFile(JSONObject diff, String outputFilePath) {
        try (FileWriter fileWriter = new FileWriter(outputFilePath)) {
            fileWriter.write(diff.toString(2)); // Pretty print JSON to file
            System.out.println("AST diff written to: " + outputFilePath);
        } catch (IOException e) {
            System.err.println("Error writing diff to file: " + e.getMessage());
        }
    }
}

