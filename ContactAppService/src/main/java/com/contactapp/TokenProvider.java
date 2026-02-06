package com.contactapp;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class TokenProvider {
	private static final String SECRET = "secretKey";
	
	public static String generateToken(String email, String password) {
		long expiry = System.currentTimeMillis() + 1000 * 60 * 60; // 1 hour
		String header = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
		String payload = String.format("{\"email\":\"%s\",\"password\":\"%s\",\"expiry\":\"%d\"}", email, password, expiry);
		String encodedHeader = Base64.getUrlEncoder().encodeToString(header.getBytes());
		String encodedPayload = Base64.getUrlEncoder().encodeToString(payload.getBytes());
		String signature = hmacsha256(encodedHeader + "." + encodedPayload, SECRET);
		String token = encodedHeader + "." + encodedPayload + "." + signature;
		return token;
	}
	
	public static String hmacsha256(String data, String key) {
		try {
			Mac mac = Mac.getInstance("HmacSha256");
			SecretKeySpec spec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSha256");
			mac.init(spec);
			byte[] bytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
			String hmacsha = Base64.getEncoder().withoutPadding().encodeToString(bytes);
			return hmacsha;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
