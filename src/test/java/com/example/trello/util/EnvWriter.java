package com.example.trello.util;

import java.io.*;
import java.nio.file.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class EnvWriter {
    private static final AtomicBoolean done = new AtomicBoolean(false);

    public static void writeOnce() {
        if (done.get()) return;
        try {
            Path allureResults = Paths.get("target", "allure-results");
            Files.createDirectories(allureResults);
            Path src = Paths.get("src", "test", "resources", "environment.properties");
            if (Files.exists(src)) {
                Files.copy(src, allureResults.resolve("environment.properties"), StandardCopyOption.REPLACE_EXISTING);
            }
            done.set(true);
        } catch (IOException e) {
            // best-effort: ignore
        }
    }
}
