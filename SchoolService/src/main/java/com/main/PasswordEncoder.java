package com.main;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

import org.springframework.stereotype.Component;

@Component
public class PasswordEncoder {

    public static String hashPassword(String password) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = messageDigest.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(bytes);
        } catch (Exception e) {
            throw new RuntimeException("Password Not Hashed...", e);
        }
    }

    public static boolean matches(String password, String encodedPassword) {
        // Correctly hash and compare
        String hashed = hashPassword(password);
        return hashed.equals(encodedPassword);
    }
}
