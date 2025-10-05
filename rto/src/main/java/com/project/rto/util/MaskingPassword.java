package com.project.rto.util;



import java.io.Console;
import java.io.IOException;

public class MaskingPassword {

	 public static String readPassword(String prompt) throws IOException {
	        System.out.print(prompt);
	        StringBuilder password = new StringBuilder();
	        while (true) {
	            int ch = System.in.read();
	            if (ch == '\n' || ch == '\r') {
	                System.out.println();
	                break;
	            } else if (ch == '\b') {
	                if (password.length() > 0) {
	                    password.deleteCharAt(password.length() - 1);
	                    System.out.print("\b \b"); // remove '*' from console
	                }
	            } else {
	                password.append((char) ch);
	                System.out.print('*'); // mask input
	            }
	        }
	        return password.toString();
	    }
}




