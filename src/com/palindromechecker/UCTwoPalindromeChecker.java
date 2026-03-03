package com.palindromechecker;

// Use Case 2 : HardedCoded String and checking Palindrome
// I have used a hardcoded string "madam" and then using for loop to check if the string is a palindrome


// @author Vivek
// @version 2.0 


public class UCTwoPalindromeChecker {
	public static void main(String[] args) {
		String dummy = "abcba";
		boolean check = true;
		for(int i=0;i<dummy.length()/2;i++) {
			if(dummy.charAt(i) != dummy.charAt(dummy.length()-i-1)) {
				check=false;
			}
		}
		
		System.out.println("hardcoded string : madam ");
		if(check==true) {
			System.out.println("Hardcoded string is a Palindrome");
		}else {
			System.out.println("Hardcoded string is not a Palindrome");
		}
	}
}
