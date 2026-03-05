package com.palindromechecker;
import java.util.*;

// We use a stack to push all characters of string
// then we pop all the elements and compare them with string characters
// @author Vivek
// @version 5.0



public class UCFivePalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Stack<Character> stack = new Stack<>();
		System.out.print("Enter a String : ");
		String str = sc.nextLine();
		
		for(char c : str.toCharArray()) {
			stack.push(c);
		}
		
		boolean check= true;
		int i=0;
		while(!stack.isEmpty()) {
			if(stack.pop() != str.charAt(i++)) {
				check=false;
				break;
			}
		}
		
		if(check) System.out.println("It is a Palindrome ");
		else System.out.println("It is not a Palindrome ");
	}
}
