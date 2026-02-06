package com.gradleencode;

import org.apache.commons.codec.binary.Base64;

public class TestMain {
	public static void main(String[] args) {
		String name = "Boomika";
		byte[] en_arr = Base64.encodeBase64(name.getBytes());
		String encode_name = new String(en_arr);
		System.out.println("After Encoding : " + encode_name);
		System.out.println("------------------------------------------------------------");
		
		byte[] de_arr = Base64.decodeBase64(encode_name.getBytes());
		String decode_name = new String(de_arr);
		System.out.println("After Decoding : " + decode_name);
		
	}
}
