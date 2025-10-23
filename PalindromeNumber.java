package com.codegnan.Assignment7;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);
		        int num = sc.nextInt();

		        int originalNum = num;
		        int reversed = 0;

		        while (num > 0) {
		            reversed = reversed * 10 + num % 10;
		            num /= 10;
		        }

		        if (reversed == originalNum) {
		            System.out.println("Palindrome");
		        } else {
		            System.out.println("Not Palindrome");
		        }

		        sc.close();
		    }
		


	}


