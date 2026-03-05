package com.palindromechecker;
import java.util.*;

// Use Case 12 : Using Strategy Pattern to resolve the strategy during run time
// Created a PalindromeCheckStrategy Interface which has a check method
// StackStrategy implements the Interface PalindromeCheckStrategy and overrides check method
// in main method we call the StackStrategy using PalindromeCheckStrategy reference

// @author Vivek
// @version 12.0

public class UCTwelvePalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string : ");
		String str = sc.nextLine();
		
		PalindromeCheckStrategy strategy = new StackStrategy();
		boolean check = strategy.check(str);
		
		if(check) System.out.println("It is a Palindrome ");
		else System.out.println("It is not a palindrome ");
	}
}
