package com.example.trello.config;

public class Config {
    public static String trelloKey() {
        String v = System.getenv("TRELLO_KEY");
        if (v == null || v.isEmpty()) {
            v = System.getProperty("TRELLO_KEY", "");
        }
        if (v.isEmpty()) throw new IllegalStateException("TRELLO_KEY is missing. Set env or -DTRELLO_KEY");
        return v;
    }

    public static String trelloToken() {
        String v = System.getenv("TRELLO_TOKEN");
        if (v == null || v.isEmpty()) {
            v = System.getProperty("TRELLO_TOKEN", "");
        }
        if (v.isEmpty()) throw new IllegalStateException("TRELLO_TOKEN is missing. Set env or -DTRELLO_TOKEN");
        return v;
    }

    public static String baseUri() {
        return "https://api.trello.com/1";
    }
}
