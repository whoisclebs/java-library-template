package com.example.myproject;

/** Greets people. Replace this example with your library. */
public final class Greeter {
    private Greeter() {}

    /**
     * Returns a greeting, without the spaces around the name.
     *
     * @param name who to greet
     * @return the greeting
     * @throws IllegalArgumentException if the name is blank
     */
    public static String greet(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("The name is blank");
        }
        return "Hello, " + name.strip() + "!";
    }
}
