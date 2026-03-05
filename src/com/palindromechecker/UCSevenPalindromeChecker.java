package com.palindromechecker;
import java.util.*;

// Use Case 7 : Using a Double Ended queue for Palindrome Check

// @author Vivek
// @version 7.0



public class UCSevenPalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Deque<Character> dq = new ArrayDeque<>();
		
		// Taking the String as input
		System.out.print("Please enter a String : ");
		String str = sc.nextLine();
		
		// Inserting the characters of string into Deque
		
		for(char c : str.toCharArray()) {
			dq.add(c);
		}
		
		
		// removing elements from first and last and comparing them
		
		boolean check = true;
		while(dq.size()>1) {
			if(dq.removeFirst() != dq.removeLast()) {
				check = false;
				break;
			}
		}
		
		// Printing the final result
		if(check) System.out.println(" It is a Palindrome ");
		else System.out.println("It is not a Palindrome ");
		
	}
}
