package org.example;

public class HelloApp {


        public static void main(String[] args) {

            String message;

            // Check if arguments are provided
            if (args.length > 0) {

                // Join all names with comma and space
                String joinedNames = String.join(", ", args);

                message = "Hello, " + joinedNames + "!";
            } else {
                // Default value
                message = "Hello, World!";
            }

            // Display output
            System.out.println(message);
        }
    }

