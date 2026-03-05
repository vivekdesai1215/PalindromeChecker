package com.palindromechecker;
import java.util.*;

// Use Case 10 : Case Insensitive and Space Ignored Palindrome Checker
// I normalize the string first by converting the string to lower case and then removing everything that is not a character

// @author Vivek
// @version 10.0



public class UCTenPalindromeChecker {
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
		
		boolean check = true;
		String normStr = strb.toString();
		
		// Iterating the string from both sides and comparing the characters to check palindrome
		for(int i=0;i<normStr.length()/2;i++) {
			if(str.charAt(i) != str.charAt(str.length()-1-i)) {
				check = false;
				break;
			}
		}
		
		// Printing the final result
		if(check) System.out.println(" It is a Palindrome ");
		else System.out.println("It is not a Palindrome ");
		
	}
}