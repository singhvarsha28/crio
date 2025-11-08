package Pack1;

import java.util.Scanner;

public class Palidromcheck {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String str = scanner.nextLine();
	        
	        boolean isPalindrome = true;
	        int length = str.length();
	        
	        for (int i = 0; i < length / 2; i++) {
	            if (str.charAt(i) != str.charAt(length - 1 - i)) {
	                isPalindrome = false;
	                break;
	            }
	        }
	        
	        if (isPalindrome) {
	            System.out.println(str + " is a palindrome.");
	        } else {
	            System.out.println(str + " is not a palindrome.");
	        }
	    }
	}