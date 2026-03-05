package com.palindromechecker;
import java.util.*;


// Use Case 6 : we push each character of string into Stack as well as Queue
// And use the LIFO and FIFO features of Stack and Queue to compare the string opposite characters

// @author Vivek
// @version 6.0

public class UCSixPalindromeChecker {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Stack<Character> stack = new Stack<>();
		Queue<Character> queue = new LinkedList<>();
		
		System.out.print("Enter a String value : ");
		String str = sc.nextLine();
		
		for(char c : str.toCharArray()) {
			stack.push(c);
			queue.offer(c);
		}
		
		boolean check = true;
		while(!stack.isEmpty()) {
			if(stack.pop() != queue.poll()) {
				check = false;
			}
		}
		
		if(check) System.out.println("It is a Palindrome");
		else System.out.println("It is not a Palindrome ");
	}
}
