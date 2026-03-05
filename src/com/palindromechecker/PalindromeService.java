package com.palindromechecker;

public class PalindromeService {
	public boolean checkPalindrome(String str) {
		int start = 0;
		int end = str.length()-1;
		boolean check = true;
		while(start<end) {
			if(str.charAt(start) != str.charAt(end)) {
				check = false;
				break;
			}
			start++;
			end--;
		}
		
		return check;
	}
}
