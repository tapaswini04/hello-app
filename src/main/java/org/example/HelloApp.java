package org.example;

public class HelloApp {

    public static void main(String[] args) {

        // Default case
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Use StringBuilder for efficient string construction
        StringBuilder names = new StringBuilder();

        // Enhanced for loop
        for (String name : args) {
            if (names.length() > 0) {
                names.append(", ");
            }
            names.append(name);
        }

        // Final output
        System.out.println("Hello, " + names.toString() + "!");
    }
}