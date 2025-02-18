package com.example.ast;

import com.example.ast.extractor.ASTExtractor;
import com.example.ast.diff_generator.ASTDiffGenerator;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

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
                System.out.println("✅ Created working directory: " + workingDir.getAbsolutePath());
            }
    
            Path workingDirPath = workingDir.toPath();
            Path originalDirPath = originalDir.toPath();
    
            // Walk through all files in original directory **excluding `working_codebase/`**
            Files.walk(originalDirPath)
                    .filter(source -> {
                        // 🚫 Exclude `working_codebase/` to prevent recursion
                        if (source.startsWith(workingDirPath)) {
                            System.err.println("❌ Skipping recursive self-copy: " + source);
                            return false;
                        }


                        // 🚫 Skip target directory (build artifacts)
                        if (source.toString().contains("/target/")) {
                            System.err.println("🚫 Skipping build directory: " + source);
                            return false;
                        }
                        return true;
                    })
                    .forEach(source -> {
                        Path destination = workingDirPath.resolve(originalDirPath.relativize(source));
    
                        try {
                            if (Files.isDirectory(source)) {
                                Files.createDirectories(destination);
                            } else if (source.toString().endsWith(".java")) {
                                Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
                                System.out.println("📄 Copied: " + source + " -> " + destination);
                            }
                        } catch (IOException e) {
                            System.err.println("❌ Error processing: " + source + " - " + e.getMessage());
                        }
                    });
    
            if (!diffFile.exists()) {
                Files.writeString(diffFile.toPath(), "{}", StandardOpenOption.CREATE);
                System.out.println("✅ Created empty diff file: " + diffFile.getAbsolutePath());
            }
    
        } catch (IOException e) {
            System.err.println("❌ Error initializing working directory: " + e.getMessage());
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
            System.err.println("File missing: " + fileName + " original : " + originalFile.getPath());
            return;
        }

        // 🔍 Debug: Print file paths
        System.out.println("🔄 Comparing original: " + originalFile.getAbsolutePath());
        System.out.println("🔄 Against modified: " + modifiedFile.getAbsolutePath());

        // Extract ASTs for original and modified versions
        Map<String, String> originalAST = ASTExtractor.extractMethodSignatures(originalFile);
        Map<String, String> modifiedAST = ASTExtractor.extractMethodSignatures(modifiedFile);

        // 🔍 Debug: Print extracted ASTs
        System.out.println("📜 Original AST: " + originalAST);
        System.out.println("📜 Modified AST: " + modifiedAST);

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

        System.out.println("Updated diff after processing: " + fileName);
    }

    /**
     * Returns the cumulative diff to provide as LLM context.
     */
    public String getCumulativeDiff() {
        return cumulativeDiff.toString(2);
    }

    public static ArrayList<File> GetJavaFiles(File dir) {
        if (!dir.exists() || !dir.isDirectory()) {
            System.err.println("❌ Invalid working directory: " + dir.getAbsolutePath());
        }
        ArrayList<File> javaFileList = new ArrayList<>();
        getJavaFilesRecurse(dir, javaFileList);
        return javaFileList;
    }

    /**
     * Recursively collects all `.java` files in a directory.
     *
     * @param dir The root directory to search.
     * @return A list of Java files.
     */
    private static void getJavaFilesRecurse(File dir, ArrayList<File> javaFileList) {
        if (!dir.exists() || !dir.isDirectory()) {
            System.err.println("❌ Invalid working directory: " + dir.getAbsolutePath());
            return; // ✅ Avoid null processing
        }
    
        // ✅ Ensure listFiles() is not null
        File[] dirArray = dir.listFiles(File::isDirectory);
        List<File> directories = (dirArray != null) ? Arrays.asList(dirArray) : List.of();
    
        File[] javaArray = dir.listFiles((d, name) -> name.endsWith(".java"));
        List<File> javaFiles = (javaArray != null) ? Arrays.asList(javaArray) : List.of();
    
        // 🔄 Recursively scan directories
        for (File innerDir : directories) {
            getJavaFilesRecurse(innerDir, javaFileList);
        }
    
        // ➕ Add Java files
        javaFileList.addAll(javaFiles);
    }

    public void TrackDirectory() {
        // 🔍 Get all Java files dynamically from the working directory
        ArrayList<File> javaFiles = LLMRefactorTracker.GetJavaFiles(workingDir);

        if (javaFiles.isEmpty()) {
            System.out.println("⚠️ No Java files found in: " + workingDir);
            return;
        }

        System.out.println("!!!!!!!!!!!! hello");

        for (File file : javaFiles) {
            System.out.println("!!!!!!!!!!!! uh oh");
            // ✅ Convert to relative path from working directory
            String relativePath = workingDir.toPath().relativize(file.toPath()).toString();
            System.out.println("🔄 Processing: " + relativePath);

            // Get accumulated changes to pass to LLM
            String contextForLLM = getCumulativeDiff();
            // System.out.println("📢 LLM context: " + contextForLLM);

            // Track changes
            try {
                trackFileChange(relativePath);
            } catch (IOException e) {
                System.err.println("❌ Error processing file: " + file.getAbsolutePath());
                e.printStackTrace();
            }
        }
    }
}
