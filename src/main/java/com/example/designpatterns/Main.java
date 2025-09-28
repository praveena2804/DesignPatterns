package com.example.designpatterns;

import com.example.designpatterns.behavioral.strategy.*;
import com.example.designpatterns.behavioral.observer.*;
import com.example.designpatterns.creational.singleton.ConfigurationManager;
import com.example.designpatterns.creational.factory.*;
import com.example.designpatterns.structural.adapter.*;
import com.example.designpatterns.structural.decorator.*;
import com.example.designpatterns.util.LoggerConfig;
import com.example.designpatterns.util.RetryHandler;

import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LoggerConfig.configure();
        logger.info("Design Patterns Demo starting...");
        ConfigurationManager cfg = ConfigurationManager.getInstance();
        logger.fine("App name: " + cfg.get("app.name", "N/A"));

        Scanner scanner = new Scanner(System.in);
        String choice = "";
        do {
            printMenu();
            System.out.print("Enter option (or 'exit'): ");
            choice = scanner.nextLine().trim();
            try {
                if ("1".equals(choice)) {
                    demoStrategy(scanner);
                } else if ("2".equals(choice)) {
                    demoObserver(scanner);
                } else if ("3".equals(choice)) {
                    demoSingleton();
                } else if ("4".equals(choice)) {
                    demoFactory(scanner);
                } else if ("5".equals(choice)) {
                    demoAdapter(scanner);
                } else if ("6".equals(choice)) {
                    demoDecorator(scanner);
                } else if ("exit".equalsIgnoreCase(choice) || "quit".equalsIgnoreCase(choice)) {
                    logger.info("Exiting per user request.");
                } else if (!choice.isEmpty()) {
                    System.out.println("Unknown option: " + choice);
                }
            } catch (Exception ex) {
                logger.severe("Demo failed: " + ex.getMessage());
                ex.printStackTrace();
            }
        } while (!choice.equalsIgnoreCase("exit") && !choice.equalsIgnoreCase("quit"));
        scanner.close();
        logger.info("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("=== Design Patterns Demo Menu ===");
        System.out.println("1) Strategy Pattern - text formatting");
        System.out.println("2) Observer Pattern - weather station");
        System.out.println("3) Singleton Pattern - configuration manager");
        System.out.println("4) Factory Method Pattern - notifications (Email/SMS) with retries");
        System.out.println("5) Adapter Pattern - legacy payment gateway adapter (with retries)");
        System.out.println("6) Decorator Pattern - message decorators (encryption/compression/logging)");
        System.out.println("Type 'exit' to quit.");
    }

    // Strategy demo
    private static void demoStrategy(Scanner scanner) {
        System.out.println("-- Strategy Pattern Demo --");
        System.out.print("Enter text to format: ");
        String text = scanner.nextLine();
        TextFormatter formatter = new TextFormatter(new UpperCaseStrategy());
        System.out.println("1) UPPER  2) lower  3) Title Case");
        System.out.print("Choose strategy (1/2/3): ");
        String opt = scanner.nextLine().trim();
        if ("1".equals(opt)) {
            formatter.setStrategy(new UpperCaseStrategy());
        } else if ("2".equals(opt)) {
            formatter.setStrategy(new LowerCaseStrategy());
        } else if ("3".equals(opt)) {
            formatter.setStrategy(new TitleCaseStrategy());
        } else {
            System.out.println("Unknown strategy, using default.");
        }
        System.out.println("Result: " + formatter.format(text));
    }

    // Observer demo
    private static void demoObserver(Scanner scanner) {
        System.out.println("-- Observer Pattern Demo (Weather Station) --");
        WeatherData station = new WeatherData();
        station.register(new CurrentConditionsDisplay("Inside"));
        station.register(new CurrentConditionsDisplay("Outside"));
        station.register(new StatisticsDisplay());
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter temperature (C): ");
            double t = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Enter humidity (%): ");
            double h = Double.parseDouble(scanner.nextLine().trim());
            station.setMeasurements(t, h);
        }
    }

    // Singleton demo
    private static void demoSingleton() {
        System.out.println("-- Singleton Pattern Demo --");
        ConfigurationManager cfg = ConfigurationManager.getInstance();
        System.out.println("app.name = " + cfg.get("app.name", "(unknown)"));
        cfg.set("custom.key", "custom.value");
        System.out.println("custom.key = " + cfg.get("custom.key", "(none)"));
    }

    // Factory demo with retry handling for transient failures
    private static void demoFactory(Scanner scanner) throws Exception {
        System.out.println("-- Factory Method Pattern Demo (Notifications) --");
        System.out.print("Notification type (email/sms): ");
        String type = scanner.nextLine().trim();
        Notification notif = NotificationFactory.create(type);
        System.out.print("Recipient: ");
        String to = scanner.nextLine().trim();
        System.out.print("Message: ");
        String message = scanner.nextLine();
        int maxAttempts = Integer.parseInt(ConfigurationManager.getInstance().get("retry.maxAttempts", "3"));
        long initial = Long.parseLong(ConfigurationManager.getInstance().get("retry.initialDelayMs", "200"));
        Callable<Void> task = new Callable<Void>() {
            @Override
            public Void call() throws Exception {
                notif.send(to, message);
                return null;
            }
        };
        RetryHandler.executeWithRetry(task, maxAttempts, initial);
        System.out.println("Notification sent (or failed after retries). Check logs for details.");
    }

    // Adapter demo with retry via RetryHandler
    private static void demoAdapter(Scanner scanner) throws Exception {
        System.out.println("-- Adapter Pattern Demo (Legacy Payment) --");
        System.out.print("Transaction id: ");
        String tx = scanner.nextLine().trim();
        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());
        LegacyPaymentGateway legacy = new LegacyPaymentGateway();
        PaymentProcessor adapter = new LegacyPaymentAdapter(legacy);
        boolean success = adapter.processPayment(tx, amount);
        System.out.println("Payment success: " + success);
    }

    // Decorator demo
    private static void demoDecorator(Scanner scanner) throws Exception {
        System.out.println("-- Decorator Pattern Demo (Message Service) --");
        System.out.print("Recipient: ");
        String to = scanner.nextLine().trim();
        System.out.print("Message: ");
        String message = scanner.nextLine();

        MessageService svc = new SimpleMessageService();
        // apply decorators dynamically
        svc = new EncryptionDecorator(svc);
        svc = new CompressionDecorator(svc);
        svc = new LoggingDecorator(svc);

        svc.sendMessage(to, message);
        System.out.println("Message pipeline executed. Check logs for details.");
    }
}
