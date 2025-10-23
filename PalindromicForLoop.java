package com.codegnan.Assignment7;

import java.util.Scanner;

public class PalindromicForLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int N = sc.nextInt();

		        int count = 0;
		        for (int i = 1; i <= N; i++) {
		            if (isPalindrome(i)) {
		                count++;
		            }
		        }

		        System.out.println(count);
		        sc.close();
		    }

		    // Helper method to check if a number is palindrome
		    public static boolean isPalindrome(int num) {
		        int original = num;
		        int reversed = 0;

		        while (num > 0) {
		            int digit = num % 10;
		            reversed = reversed * 10 + digit;
		            num /= 10;
		        }

		        return original == reversed;
		    }
		


	}


