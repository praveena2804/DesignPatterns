package com.example.designpatterns.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.*;

public class LoggerConfig {
    public static void configure() {
        try {
            Logger root = Logger.getLogger("");
            // remove default handlers
            for (Handler h : root.getHandlers()) {
                root.removeHandler(h);
            }

            // ensure logs folder exists
            Path logs = Path.of("logs");
            if (!Files.exists(logs)) Files.createDirectories(logs);

            Handler console = new ConsoleHandler();
            console.setLevel(Level.INFO);
            console.setFormatter(new SimpleFormatter());

            Handler file = new FileHandler("logs/app.log", true);
            file.setLevel(Level.FINE);
            file.setFormatter(new SimpleFormatter());

            root.addHandler(console);
            root.addHandler(file);
            root.setLevel(Level.FINE);
        } catch (IOException ex) {
            System.err.println("Failed to initialize logger: " + ex.getMessage());
        }
    }
}
