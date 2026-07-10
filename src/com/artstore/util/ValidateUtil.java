package com.artstore.util;

//prevents invalid data to enter into system
public class ValidateUtil {
	//A regex is a pattern used to check whether a string matches a required format.
	private ValidateUtil() {
		
	}
	
	public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
											   //harshad137    @ domain       $-end of string
	private static final String PHONE_REGEX = "^[6-9][0-9]{9}$";
											//starting |followed by
											//of string|9 digits
	//phone are stored as string because they are not used for calculations
	public static boolean isValidEmail(String email) {
		return email.matches(EMAIL_REGEX);
	}
	public static boolean isValidPhone(String phone) {
	    return phone.matches(PHONE_REGEX);
	}
	public static boolean isValidQuantity(int quantity) {
	    return quantity > 0;
	}
	public static boolean isValidPrice(double price) {
	    return price > 0;
	}
}
