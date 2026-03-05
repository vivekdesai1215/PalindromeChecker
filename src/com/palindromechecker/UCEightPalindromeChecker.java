package com.palindromechecker;
import java.util.*;

// Use Case 8 : Using a LinkedList to check Palindrome


// @author Vivek
// @version 8.0



public class UCEightPalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		LinkedList<Character> list = new LinkedList<>();
		
		// Taking the String as input
		System.out.print("Please enter a String : ");
		String str = sc.nextLine();
		
		// Inserting the characters of string into LinkedList
		
		for(char c : str.toCharArray()) {
			list.add(c);
		}
		
		
		// removing elements from first and last and comparing them
		
		boolean check = true;
		while(list.size()>1) {
			if(list.removeFirst() != list.removeLast()) {
				check = false;
				break;
			}
		}
		
		// Printing the final result
		if(check) System.out.println(" It is a Palindrome ");
		else System.out.println("It is not a Palindrome ");
		
	}
}