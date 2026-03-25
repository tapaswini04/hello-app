package org.example;

public class HelloApp {

    public static void main(String[] args) {

        // Check if arguments are provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Use String.join() to concatenate names
            String names = String.join(", ", args);
            System.out.println("Hello, " + names + "!");
        }
    }
}