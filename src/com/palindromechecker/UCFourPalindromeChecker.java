

package com.palindromechecker;
import java.util.*;

// Use Case 4 : I take String as user Input, convert it into Char Array and then use a while loop to check the char array from both ends
// and conditionally print message wheather string is palindrome or not.

// @author Vivek
// @version 4.0


public class UCFourPalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String value;
		System.out.println("Please enter a string for palindrome check");
		value = sc.nextLine();
		boolean check=true;
		
		char[] charArray = value.toCharArray();
		int start = 0;
		int end = charArray.length-1;
		while(start<end) {
			if(charArray[start]!=charArray[end]) {
				check=false;
				break;
			}
			start++;
			end--;
		}
		
		System.out.println("Origin String : "+value);
		
		if(check) {
			System.out.println("It is a Palindrome");
		}else {
			System.out.println("This is not a palindrome");
		}
	}
}
