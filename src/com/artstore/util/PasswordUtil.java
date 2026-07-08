package com.artstore.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class PasswordUtil {
	private PasswordUtil() {

    }
	
	public static String hashPassword(String password) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256"); //creates an sha256 hashing object
			//we don't write new() because messagedigest is an abstract class
			
			byte[] hashBytes = md.digest(password.getBytes());
			
			StringBuilder hexString = new StringBuilder();
			for (byte b : hashBytes) {
			    hexString.append(String.format("%02x", b));
			}
			return hexString.toString();
		}catch(NoSuchAlgorithmException e) {
			throw new RuntimeException("SHA-256 algorithm not found.", e);
		}
		
	}
}
