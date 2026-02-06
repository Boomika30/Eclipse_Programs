package com.usercrudapp;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class TokenProvider {
	public static final String SECRETKEY = "secretKey";
	
	public static String generateToken(String username, String email) throws Exception {
		long expiry = System.currentTimeMillis() + 1000 * 60 * 10;
		String headerPart = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
		String payloadPart = String.format("{\"username\":\"%s\",\"email\":\"%s\",\"expiry\":\"%d\"}", username, email, expiry);
		String headerEncode = Base64.getUrlEncoder().encodeToString(headerPart.getBytes());
		String payloadEncode = Base64.getUrlEncoder().encodeToString(payloadPart.getBytes());
		String signature = hmacsha256(headerPart + "." + payloadPart, SECRETKEY);
		String token = headerEncode + "." + payloadEncode + "." + signature;
		return token;
	}
	
	public static boolean validateToken(String token) {
		String[] parts = token.split("\\.");
		if (parts.length != 3) {
			return false;
		}
		
		String header = parts[0];
		String payloadEncoded = parts[1];
		String signature = parts[2];
		
		try {
			if (!signature.equals(hmacsha256(header + "." + payloadEncoded, SECRETKEY))) {
				System.out.println("Invalid signature");
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		// decoding the encoded payload string
		String payload = new String(Base64.getUrlDecoder().decode(payloadEncoded.getBytes()));
		String expiry = payload.split("\"exp\":\"")[1].split("\"")[0];
		long expiryTime = Long.parseLong(expiry);
		
		return expiryTime > System.currentTimeMillis();
	}
	
	public static String extractUsername(String token) {
		String[] parts = token.split("\\.");
		String payloadEncoded = parts[1];
		String payload = new String(Base64.getUrlDecoder().decode(payloadEncoded.getBytes()));
		String username = payload.split("\"username\":\"")[1].split("\"")[0];
		return username;
	}
	
	public static String extractEmail(String token) {
		String[] parts = token.split("\\.");
		String payloadEncoded = parts[1];
		String payload = new String(Base64.getUrlDecoder().decode(payloadEncoded.getBytes()));
		String email = payload.split("\"email\":\"")[1].split("\"")[0];
		return email;
	}
	
	public static String hmacsha256(String data, String secret) throws Exception {
		Mac mac = Mac.getInstance("HmacSHA256");
		SecretKeySpec spec = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
		mac.init(spec);
		byte[] bytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
		String hmacsha = Base64.getEncoder().withoutPadding().encodeToString(bytes);
		return hmacsha;
	}
}
