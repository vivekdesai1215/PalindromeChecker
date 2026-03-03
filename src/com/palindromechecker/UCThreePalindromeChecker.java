package com.palindromechecker;
import java.util.*;

// Use Case 3 : I take String as user Input, and reverse it using loop and then compare the two strings using .equals()
// and conditionally print message wheather string is palindrome or not.

// @author Vivek
// @version 3.0


public class UCThreePalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String value;
		System.out.println("Please enter a string for palindrome check");
		value = sc.nextLine();
		String value02="";
		for(int i = value.length()-1;i>=0;i--) {
			value02 += value.charAt(i);

		}
		
		System.out.println("Origin String : "+value);
		System.out.println("Reverse String : "+value02);
		
		if(value.equals(value02)) {
			System.out.println("It is a Palindrome");
		}else {
			System.out.println("This is not a palindrome");
		}
	}
}
