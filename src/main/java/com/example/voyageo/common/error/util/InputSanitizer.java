package com.example.voyageo.common.error.util;

import java.util.regex.Pattern;

public final class InputSanitizer {

    private static final Pattern DANGEROUS =
            Pattern.compile("[<>\"';&|\\\\$`]");

    private InputSanitizer(){}

    public static String sanitize(String input){

        if(input == null) return null;

        return DANGEROUS.matcher(input).replaceAll("");
    }

    public static String sanitizeForPrompt(String input){

        if(input == null) return "";

        return input
                .replace("\n"," ")
                .replace("\r"," ")
                .replaceAll("[{}\\[\\]]","");
    }
}