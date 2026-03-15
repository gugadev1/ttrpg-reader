package com.ttrpg;

// Wrapper class to bypass JavaFX module path requirements when running from an IDE or jar
public class Main {
    public static void main(String[] args) {
        App.launch(App.class, args);
    }
}
