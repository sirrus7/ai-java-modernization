package com.example.ast;

import com.example.ast.extractor.ASTExtractor;
import com.example.ast.diff_generator.ASTDiffGenerator;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

public class LLMRefactorTracker {
    private final File originalDir;
    private final File workingDir;
    private final File diffFile;
    private JSONObject cumulativeDiff;

    public LLMRefactorTracker(String originalPath, String workingPath, String diffPath) {
        this.originalDir = new File(originalPath);
        this.workingDir = new File(workingPath);
        this.diffFile = new File(diffPath);
        this.cumulativeDiff = loadCumulativeDiff();
    }

    /**
     * Initializes the working directory by copying all Java files from original to working dir.
     */
    public void initializeWorkingDirectory() {
        try {
            if (!workingDir.exists()) {
                workingDir.mkdirs();
                System.out.println("Created working directory: " + workingDir.getAbsolutePath());
            }

            // Walk through all files in the original directory
            Files.walk(originalDir.toPath())
                    .forEach(source -> {
                        Path destination = workingDir.toPath().resolve(originalDir.toPath().relativize(source));

                        try {
                            if (Files.isDirectory(source)) {
                                // Ensure directories are created before copying files
                                Files.createDirectories(destination);
                            } else if (source.toString().endsWith(".java")) {
                                // Copy Java files while preserving folder structure
                                Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
                                System.out.println("Copied: " + source + " -> " + destination);
                            }
                        } catch (IOException e) {
                            System.err.println("Error processing: " + source + " - " + e.getMessage());
                        }
                    });

            // Ensure diffs.json exists
            if (!diffFile.exists()) {
                Files.writeString(diffFile.toPath(), "{}", StandardOpenOption.CREATE);
                System.out.println("Created empty diff file: " + diffFile.getAbsolutePath());
            }

        } catch (IOException e) {
            System.err.println("Error initializing working directory: " + e.getMessage());
        }
    }

    /**
     * Loads the existing diff file to track changes over time.
     */
    private JSONObject loadCumulativeDiff() {
        if (diffFile.exists()) {
            try {
                String content = Files.readString(diffFile.toPath());
                return new JSONObject(content);
            } catch (IOException e) {
                System.err.println("Error loading previous diff: " + e.getMessage());
            }
        }
        return new JSONObject();
    }

    /**
     * Tracks changes for a single file after LLM modification.
     * @param fileName The name of the file being refactored.
     */
    public void trackFileChange(String fileName) throws IOException {
        File originalFile = new File(originalDir, fileName);
        File modifiedFile = new File(workingDir, fileName);

        if (!originalFile.exists() || !modifiedFile.exists()) {
            System.err.println("File missing: " + fileName);
            return;
        }

        // Extract ASTs for original and modified versions
        Map<String, String> originalAST = ASTExtractor.extractMethodSignatures(originalFile);
        Map<String, String> modifiedAST = ASTExtractor.extractMethodSignatures(modifiedFile);

        // Detect changes
        JSONObject changes = ASTDiffGenerator.detectChanges(
                Map.of(fileName, originalAST),
                Map.of(fileName, modifiedAST)
        );

        // Merge new changes into cumulative diff
        if (changes.has(fileName)) {
            cumulativeDiff.put(fileName, changes.getJSONObject(fileName));
        }

        // Save updated cumulative diff
        ASTDiffGenerator.writeDiffToFile(cumulativeDiff, diffFile.getAbsolutePath());

        // Overwrite original file with modified version for tracking
        Files.copy(modifiedFile.toPath(), originalFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Updated diff after processing: " + fileName);
    }

    /**
     * Returns the cumulative diff to provide as LLM context.
     */
    public String getCumulativeDiff() {
        return cumulativeDiff.toString(2);
    }
}
