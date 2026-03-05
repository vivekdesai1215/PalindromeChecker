package com.palindromechecker;
import java.util.*;

// Use Case 9 : Checking for Palindrome using Recursion

// @author Vivek
// @version 9.0



public class UCNinePalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Deque<Character> dq = new ArrayDeque<>();
		
		// Taking the String as input
		System.out.print("Please enter a String : ");
		String str = sc.nextLine();
		
		
		// Using recursive function to check if the string is palindrome
		boolean check = recursiveCheck(str,0,str.length()-1);
		
		
		if(check) System.out.println(" It is a Palindrome ");
		else System.out.println("It is not a Palindrome ");
		
	}
	
	// This function at any point checks two characters of string from first and last 
	// If it finds the characters different then it returns false, else it moves the start and end pointers closer
	public static boolean recursiveCheck(String str,int start,int end) {
		if(start<=end) {
			return true;
		}
		if(str.charAt(start) != str.charAt(end)) {
			return false;
		}
		
		return recursiveCheck(str,start++,end--);
	}
}