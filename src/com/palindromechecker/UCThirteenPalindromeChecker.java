package com.palindromechecker;
import java.util.*;

//Use Case 13 : Comparing time taken by different algorithms to check Palindrome
// I have used three methods - stack , LinkedList, Two Pointer 
// I calculate the time using System.nanoTime()

//@author Vivek
//@version 13.0

public class UCThirteenPalindromeChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string : ");
		String str = sc.nextLine();
		
		
		// Checking 1st Palindrome Check method
		long startTime = System.nanoTime();
		boolean check = twoPointerMethod(str);
		long endTime = System.nanoTime();
		System.out.println("Time taken by Two Pointer method is + "+(endTime - startTime)+"ns");
		
		long startTime02 = System.nanoTime();
		boolean check02 = stackMethod(str);
		long endTime02 = System.nanoTime();
		System.out.println("Time taken by Stack method is + "+(endTime02-startTime02)+"ns");
		
		
		long startTime03 = System.nanoTime();
		boolean check03 = LLMethod(str);
		long endTime03 = System.nanoTime();
		System.out.println("Time taken by Stack method is + "+(endTime03-startTime03)+"ns");
	}
	
	public static boolean twoPointerMethod(String str) {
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
	
	public static boolean stackMethod(String str) {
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
	
	public static boolean LLMethod(String str) {
		LinkedList<Character> list = new LinkedList<>();
		
		for(char c : str.toCharArray()) {
			list.add(c);
		}
		
		boolean check = true;
		while(list.size()>1) {
			if(list.removeFirst() != list.removeLast()) {
				check = false;
				break;
			}
		}
		return check;
	}
}
