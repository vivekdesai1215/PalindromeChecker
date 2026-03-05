package com.palindromechecker;
import java.util.*;

// Use Case 11 : OOPS Based PalindromeChecker
// Creating a new class PalindromeService and method checkPalindrome to check if the given string is a palindrome
// I extended the Use Case 10 and made this case Insensitive and Space Ignoring

// @author Vivek
// @version 11.0



public class UCElevenPalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Taking the String as input
		System.out.print("Please enter a String : ");
		String str = sc.nextLine();
		
		// Normalizing String 
		// Converting the string to lower case
		// Then removing everything that is not a lower case alphabet
		StringBuilder strb = new StringBuilder();
		
		str = str.toLowerCase();
		for(char c : str.toCharArray()) {
			if(c==' ' || (c<'a')|| c>'z') {
				continue;
			}else {
				strb.append(c);
			}
		}
		System.out.println("The Normalised String is : "+strb.toString() );
		
		String normStr = strb.toString();
		
		
		// Using the PalindromeService class checkPalindrome method to check the String
		PalindromeService palindromeService = new PalindromeService();
		boolean check = palindromeService.checkPalindrome(normStr);
		
		
		// Printing the final result
		if(check) System.out.println(" It is a Palindrome ");
		else System.out.println("It is not a Palindrome ");
		
	}
}