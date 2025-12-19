package org.example.Creational;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Singleton Design Pattern Example - Logger System
 * This pattern ensures a class has only one instance and provides a global
 * point of access to it.
 * 
 * Use cases:
 * - Logging
 * - Configuration Management
 * - Database Connections
 * - Thread Pools
 */

public class Singleton {

    // Private static instance (lazy initialization with thread safety)
    private static volatile Logger instance;

    // Private constructor prevents instantiation from other classes
    private Singleton() {
        throw new AssertionError("Cannot instantiate Singleton class");
    }

    /**
     * Logger class implementing Singleton pattern
     * Thread-safe implementation using double-checked locking
     */
    public static class Logger {

        // The single instance
        private static volatile Logger instance;

        // List to store log messages
        private List<String> logs;

        // Date formatter for timestamps
        private DateTimeFormatter formatter;

        // Private constructor
        private Logger() {
            logs = new ArrayList<>();
            formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            log("INFO", "Logger initialized");
        }

        /**
         * Thread-safe getInstance method using double-checked locking
         * This approach minimizes synchronization overhead
         */
        public static synchronized Logger getInstance() {
            if (instance == null) {
                synchronized (Logger.class) {
                    if (instance == null) {
                        instance = new Logger();
                    }
                }
            }
            return instance;
        }

        /**
         * Log a message with timestamp and level
         */
        public void log(String level, String message) {
            String timestamp = LocalDateTime.now().format(formatter);
            String logEntry = String.format("[%s] [%s] %s", timestamp, level, message);
            logs.add(logEntry);
            System.out.println(logEntry);
        }

        /**
         * Log an INFO level message
         */
        public void info(String message) {
            log("INFO", message);
        }

        /**
         * Log a WARNING level message
         */
        public void warn(String message) {
            log("WARN", message);
        }

        /**
         * Log an ERROR level message
         */
        public void error(String message) {
            log("ERROR", message);
        }

        /**
         * Log a DEBUG level message
         */
        public void debug(String message) {
            log("DEBUG", message);
        }

        /**
         * Display all logs
         */
        public void showAllLogs() {
            System.out.println("\n========== ALL LOGS ==========");
            for (String logEntry : logs) {
                System.out.println(logEntry);
            }
            System.out.println("==============================\n");
        }

        /**
         * Get total number of log entries
         */
        public int getLogCount() {
            return logs.size();
        }

        /**
         * Clear all logs
         */
        public void clearLogs() {
            logs.clear();
            info("Logs cleared");
        }
    }

    /**
     * Demonstration of Singleton Logger
     */
    public static void main(String[] args) {
        System.out.println("=== Singleton Pattern - Logger Example ===\n");

        // Get the logger instance
        Logger logger1 = Logger.getInstance();
        logger1.info("Application started");
        logger1.debug("Initializing components...");

        // Simulate some operations
        logger1.info("Processing user request");
        logger1.warn("Low memory warning");

        // Get another "instance" - this will be the same object
        Logger logger2 = Logger.getInstance();
        logger2.error("Failed to connect to database");
        logger2.info("Retrying connection...");

        // Verify both references point to the same instance
        System.out.println("\n--- Singleton Verification ---");
        System.out.println("logger1 == logger2: " + (logger1 == logger2));
        System.out.println("logger1 hashCode: " + logger1.hashCode());
        System.out.println("logger2 hashCode: " + logger2.hashCode());

        // Show total log count
        System.out.println("\nTotal logs: " + logger1.getLogCount());

        // Display all logs
        logger1.showAllLogs();

        // Demonstrate thread safety
        System.out.println("=== Testing Thread Safety ===\n");
        testThreadSafety();
    }

    /**
     * Test thread safety of Singleton implementation
     */
    private static void testThreadSafety() {
        // Create multiple threads trying to get logger instance
        Thread thread1 = new Thread(() -> {
            Logger logger = Logger.getInstance();
            logger.info("Log from Thread 1");
        });

        Thread thread2 = new Thread(() -> {
            Logger logger = Logger.getInstance();
            logger.info("Log from Thread 2");
        });

        Thread thread3 = new Thread(() -> {
            Logger logger = Logger.getInstance();
            logger.info("Log from Thread 3");
        });

        // Start all threads
        thread1.start();
        thread2.start();
        thread3.start();

        // Wait for all threads to complete
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            Logger.getInstance().error("Thread interrupted: " + e.getMessage());
        }

        System.out.println("\nThread safety test completed!");
        System.out.println("Final log count: " + Logger.getInstance().getLogCount());
    }
}
