package com.ttta.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class StringUtils {

    public static String textToSHA256(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Text hashing error", e);
        }
    }

    public static boolean isValidLogin(String login) {
        if (login == null || login.isEmpty()) {
            return false;
        }
        
        if (login.length() < 3 || login.length() > 16) {
            return false;
        }
        
        // Regular expression:
        // ^ - start of string
        // [a-zA-Z] - first character must be a letter
        // [a-zA-Z0-9_-]* - followed by letters, numbers, underscores, or hyphens
        // $ - end of string
        String loginPattern = "^[a-zA-Z][a-zA-Z0-9_-]*$";
        return login.matches(loginPattern);
    }

    public static boolean isValidPassword(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }
        
        // Check minimum length
        if (password.length() < 8) {
            return false;
        }
        
        // Check for capital letter
        if (!password.matches(".*[A-Z].*")) {
            return false;
        }
        
        // Check for lowercase letters
        if (!password.matches(".*[a-z].*")) {
            return false;
        }
        
        // Check for numbers
        if (!password.matches(".*\\d.*")) {
            return false;
        }
        
        // Check for special characters
        if (!password.matches(".*[@#$%^&+=!*()_\\-.].*")) {
            return false;
        }
        
        return true;
    }
    
    public static String formatToLowerCase(String str) {
        return str.strip().toLowerCase();
    }
}
