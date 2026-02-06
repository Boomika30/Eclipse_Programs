package com.main;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class JwtUtil {
	public static final String SECRET = "mySecretKey";
	
	public static String generateToken(String username, String role) {
		long exp = System.currentTimeMillis() + 1000 * 60 * 60;
		String headerString = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
		String payloadString = String.format("{\"username\":\"%s\",\"role\":\"%s\",\"exp\":\"%d\"}", username, role, exp);
		String header = Base64.getUrlEncoder().encodeToString(headerString.getBytes());
		String payloadEncoded = Base64.getUrlEncoder().encodeToString(payloadString.getBytes());
		String signature = hmacSha256(header + "." + payloadEncoded, SECRET);
		return header + "." + payloadEncoded + "." + signature;
	}
	
	public static boolean validateToken(String token) {
	    try {
	        String[] parts = token.split("\\.");
	        if (parts.length != 3) return false;

	        String header = parts[0];
	        String payloadEncoded = parts[1];
	        String signature = parts[2];

	        String expectedSignature = hmacSha256(header + "." + payloadEncoded, SECRET);
	        if (!signature.equals(expectedSignature)) {
	            System.out.println("Invalid Signature");
	            return false;
	        }

	        String payload = new String(Base64.getUrlDecoder().decode(payloadEncoded));
	        String expString = payload.split("\"exp\":\"")[1].split("\"")[0];
	        long exp = Long.parseLong(expString);

	        System.out.println("Decoded Payload: " + payload);
	        System.out.println("Expiration Time: " + exp);
	        System.out.println("Current Time: " + System.currentTimeMillis());

	        return exp > System.currentTimeMillis();
	    } catch (Exception e) {
	        System.out.println("Token validation error: " + e.getMessage());
	        return false;
	    }
	}
	
	public static String extractUsename(String token) {
		String payload = new String(Base64.getUrlDecoder().decode(token.split("\\.")[1]));
		return payload.split("\"sub\":\"")[1].split("\"")[0];
	}
	
	public static String extractRole(String token) {
		String payload = new String(Base64.getUrlDecoder().decode(token.split("\\.")[1]));
		return payload.split("\"role\":\"")[1].split("\"")[0];
	}
	
	public static String hmacSha256(String data, String secret) {
		try {
			Mac mac = Mac.getInstance("HmacSHA256");
			SecretKeySpec spec = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
			mac.init(spec);
			byte[] bytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
			return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
		} catch (Exception e) {
			throw new RuntimeException("HmacSHA256 Error", e);
		}
	}
}
