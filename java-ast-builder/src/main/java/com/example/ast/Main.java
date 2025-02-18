package com.example.ast;

import java.io.IOException;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.example.ast.LLMRefactorTracker;

public class Main {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java -jar java-ast-transformer.jar <original-dir> <working-dir> <diff-file> [--init]");
            return;
        }

        String originalDir = args[0];
        String workingDir = args[1];
        String diffFile = args[2];

        LLMRefactorTracker refactorTracker = new LLMRefactorTracker(originalDir, workingDir, diffFile);

        // If --init flag is passed, setup directories and exit
        if (args.length == 4 && args[3].equals("--init")) {
            refactorTracker.initializeWorkingDirectory();
            System.out.println("✅ Initialization complete.");
            return;
        }

        System.out.println("excuse me");

        // Track changes in directory
        refactorTracker.TrackDirectory();

    }
}
