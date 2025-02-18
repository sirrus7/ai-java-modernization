package com.example.ast.tracker;

import com.example.ast.LLMRefactorTracker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

class LLMRefactorTrackerTest {
    private static final String TEST_ORIGINAL_DIR = "src/test/resources";
    private static final String TEST_WORKING_DIR = "src/test/temp_working_codebase";
    private static final String TEST_DIFF_FILE = "src/test/temp_diffs.json";
    private static final String TEST_FILE_NAME = "TestClass.java";

    private LLMRefactorTracker tracker;

    @BeforeEach
    void setUp() {
        tracker = new LLMRefactorTracker(TEST_ORIGINAL_DIR, TEST_WORKING_DIR, TEST_DIFF_FILE);

        // Ensure a clean test setup
        deleteDirectory(new File(TEST_WORKING_DIR));
        deleteFile(new File(TEST_DIFF_FILE));

        // Initialize the working directory (copies files from resources)
        tracker.initializeWorkingDirectory();
    }

    @Test
    void testTrackFileChange() throws IOException {
        // Ensure the working file (copied version) exists in the tracking directory
        File workingFile = new File(TEST_WORKING_DIR, TEST_FILE_NAME);
        assertTrue(workingFile.exists(), "Working file should exist after initialization");

        // ✅ Modify only the copied version inside working_codebase/
        String modifiedContent = """
            public class TestClass {
                public void myMethod(int x) {
                    System.out.println("Modified Method");
                }

                protected int computeSum(int a, int b) {
                    return a + b;
                }
            }
        """;
        Files.writeString(workingFile.toPath(), modifiedContent);  // ✅ Modify the tracked copy

        // Track changes after modification
        tracker.trackFileChange(TEST_FILE_NAME);

        // Read the diff file
        String diffContent = Files.readString(Paths.get(TEST_DIFF_FILE));
        JSONObject diffJson = new JSONObject(diffContent);

        // 🔥 Debugging: Print the full diff content 🔥
        System.out.println("==== JSON Diff Output ====");
        System.out.println(diffJson.toString(2));

        // Ensure changes were detected
        assertTrue(diffJson.has(TEST_FILE_NAME), "Diff file should contain changes for the modified file");

        // ✅ FIX: Update test to only check for method name/signature changes
        JSONObject testFileDiff = diffJson.getJSONObject(TEST_FILE_NAME);

        // We expect anotherMethod to be detected as removed
        assertTrue(testFileDiff.has("anotherMethod"), "anotherMethod should be detected as removed");
        assertEquals("removed", testFileDiff.getString("anotherMethod"));

        // We should NOT expect a change for `myMethod` since only the body changed
        assertFalse(testFileDiff.has("myMethod"), "myMethod should NOT appear in the diff since only the body changed");
    }

    /**
     * Deletes a directory and all its contents.
     */
    private void deleteDirectory(File directory) {
        if (directory.exists()) {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        deleteDirectory(file);
                    } else {
                        file.delete();
                    }
                }
            }
            directory.delete();
        }
    }

    /**
     * Deletes a single file.
     */
    private void deleteFile(File file) {
        if (file.exists()) {
            file.delete();
        }
    }
}
