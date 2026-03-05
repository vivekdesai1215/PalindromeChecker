package com.palindromechecker;
import java.util.*;


public class StackStrategy implements PalindromeCheckStrategy{
	public boolean check(String str) {
		Stack<Character> stack = new Stack<>();
		
		for(char c : str.toCharArray()) {
			stack.push(c);
		}
		boolean check = true;
		for(char c : str.toCharArray()) {
			if(c != stack.pop()) {
				check = false;
				break;
			}
		}
		return check;
	}
}
